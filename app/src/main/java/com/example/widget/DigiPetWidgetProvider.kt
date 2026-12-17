package com.example.widget

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.RemoteViews
import com.example.MainActivity
import com.example.R
import com.example.data.DigiPetDatabase
import com.example.data.DigiPetRepository
import com.example.data.PetStateEntity
import com.example.engine.CareEvolutionEngine
import com.example.model.DigimonSpecies
import com.example.model.ShellTheme
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch

class DigiPetWidgetProvider : AppWidgetProvider() {

    override fun onUpdate(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetIds: IntArray
    ) {
        val appContext = context.applicationContext
        val pendingResult = goAsync()
        widgetScope.launch {
            try {
                val repo = DigiPetRepository(DigiPetDatabase.getInstance(appContext).digiPetDao())
                val pet = repo.ensureInitialized()
                val sim = CareEvolutionEngine.simulateElapsedTime(pet, System.currentTimeMillis())
                val latest = sim.updatedState
                if (latest != pet) {
                    repo.savePetState(latest)
                }
                for (id in appWidgetIds) {
                    val options = appWidgetManager.getAppWidgetOptions(id)
                    val views = DigiPetWidgetUpdater.buildRemoteViews(
                        context = appContext,
                        pet = latest,
                        options = options,
                        feedbackMessage = null,
                        appWidgetId = id
                    )
                    appWidgetManager.updateAppWidget(id, views)
                }
            } catch (t: Throwable) {
                Log.e(TAG, "Error updating DigiPet widget", t)
            } finally {
                pendingResult.finish()
            }
        }
    }

    override fun onAppWidgetOptionsChanged(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetId: Int,
        newOptions: Bundle
    ) {
        val appContext = context.applicationContext
        val pendingResult = goAsync()
        widgetScope.launch {
            try {
                val repo = DigiPetRepository(DigiPetDatabase.getInstance(appContext).digiPetDao())
                val pet = repo.ensureInitialized()
                val views = DigiPetWidgetUpdater.buildRemoteViews(
                    context = appContext,
                    pet = pet,
                    options = newOptions,
                    feedbackMessage = null,
                    appWidgetId = appWidgetId
                )
                appWidgetManager.updateAppWidget(appWidgetId, views)
            } catch (t: Throwable) {
                Log.e(TAG, "Error resizing DigiPet widget", t)
            } finally {
                pendingResult.finish()
            }
        }
    }

    override fun onReceive(context: Context, intent: Intent) {
        super.onReceive(context, intent)
        val action = intent.action ?: return
        if (action !in setOf(ACTION_FEED, ACTION_CLEAN, ACTION_HEAL, ACTION_LIGHTS)) return

        val appContext = context.applicationContext
        val pendingResult = goAsync()
        widgetScope.launch {
            try {
                val repo = DigiPetRepository(DigiPetDatabase.getInstance(appContext).digiPetDao())
                val now = System.currentTimeMillis()
                val rawPet = repo.ensureInitialized(now)
                val sim = CareEvolutionEngine.simulateElapsedTime(rawPet, now)
                val pet = sim.updatedState
                val species = CareEvolutionEngine.speciesOf(pet)

                val (updatedPet, feedback) = handleWidgetAction(
                    action = action,
                    pet = pet,
                    species = species,
                    repo = repo,
                    now = now
                )
                // Record feedback BEFORE saving to Room so any concurrent ViewModel sync preserves it!
                DigiPetWidgetUpdater.rememberFeedback(feedback, now)
                repo.savePetState(updatedPet)
                val widgetId = intent.getIntExtra(
                    AppWidgetManager.EXTRA_APPWIDGET_ID,
                    AppWidgetManager.INVALID_APPWIDGET_ID
                )
                DigiPetWidgetUpdater.pushUpdateToAll(
                    context = appContext,
                    pet = updatedPet,
                    feedback = feedback,
                    fallbackWidgetId = widgetId
                )
            } catch (t: Throwable) {
                Log.e(TAG, "Error handling widget action: $action", t)
            } finally {
                pendingResult.finish()
            }
        }
    }

    private suspend fun handleWidgetAction(
        action: String,
        pet: PetStateEntity,
        species: DigimonSpecies,
        repo: DigiPetRepository,
        now: Long
    ): Pair<PetStateEntity, String> {
        if (species == DigimonSpecies.DIGITAMA) {
            return if (action == ACTION_FEED) {
                if (pet.pendingEvolution) {
                    // Allow hatching the Digitama directly from the widget!
                    val hatched = pet.copy(
                        speciesName = DigimonSpecies.BOTAMON.name,
                        stageEnteredAtEpochMs = now,
                        lastTickEpochMs = now,
                        hunger = 3,
                        strength = 2,
                        weight = DigimonSpecies.BOTAMON.minWeight,
                        carePointsStage = 0,
                        pendingEvolution = false
                    )
                    repo.unlockSpecies(DigimonSpecies.BOTAMON, winRate = 0, nowMs = now)
                    repo.logEvent(
                        category = "EVOLVE",
                        title = "¡Nació Botamon! (Widget)",
                        detail = "El Digitama eclosionó desde tu pantalla de inicio.",
                        timestampMs = now
                    )
                    hatched to "¡Nació Botamon!"
                } else {
                    val warmed = pet.copy(
                        carePointsStage = pet.carePointsStage + 1,
                        lastTickEpochMs = now
                    )
                    val pct = (CareEvolutionEngine.evolutionProgress(warmed, now) * 100f).toInt()
                    val ready = pct >= 100
                    warmed.copy(pendingEvolution = warmed.pendingEvolution || ready) to
                        if (ready) "¡Listo! Pulsa ECLOSIÓN otra vez" else "¡Calor dado! ($pct%)"
                }
            } else {
                pet to "Pulsa CALOR para eclosionar el Digitama"
            }
        }

        if (pet.isSleeping && action != ACTION_LIGHTS) {
            return pet to "Zzz... Pulsa LUZ para despertar"
        }

        return when (action) {
            ACTION_FEED -> {
                if (pet.hunger >= 4) {
                    pet to "${species.displayName} ya está lleno (4/4)"
                } else {
                    val fed = pet.copy(
                        hunger = (pet.hunger + 1).coerceAtMost(4),
                        weight = (pet.weight + 1).coerceAtMost(99),
                        carePointsStage = pet.carePointsStage + 1,
                        emptyStatMinutes = 0,
                        lastTickEpochMs = now
                    )
                    val ready = !fed.pendingEvolution &&
                        species.canEvolveFurther() &&
                        CareEvolutionEngine.evolutionProgress(fed, now) >= 1f
                    val finalPet = fed.copy(pendingEvolution = fed.pendingEvolution || ready)
                    repo.logEvent(
                        category = "FEED",
                        title = "Carne desde Widget",
                        detail = "${species.displayName} comió carne (+1 Hambre).",
                        timestampMs = now
                    )
                    finalPet to if (ready) "¡Evolución lista! Abre DigiPet" else "¡Carne dada! Hambre ${finalPet.hunger}/4"
                }
            }

            ACTION_CLEAN -> {
                val hadPoop = pet.poopCount > 0
                val cleaned = pet.copy(
                    poopCount = 0,
                    emptyStatMinutes = 0,
                    carePointsStage = if (hadPoop) pet.carePointsStage + 1 else pet.carePointsStage,
                    lastTickEpochMs = now
                )
                if (hadPoop) {
                    repo.logEvent(
                        category = "CLEAN",
                        title = "Limpieza desde Widget",
                        detail = "El visor quedó limpio para ${species.displayName}.",
                        timestampMs = now
                    )
                }
                cleaned to if (hadPoop) "¡Visor limpio!" else "Sin desechos • Todo limpio"
            }

            ACTION_HEAL -> {
                if (!pet.isSick) {
                    pet to "${species.displayName} está sano"
                } else {
                    val healed = pet.copy(
                        isSick = false,
                        carePointsStage = pet.carePointsStage + 1,
                        lastTickEpochMs = now
                    )
                    repo.logEvent(
                        category = "HEAL",
                        title = "Medicina desde Widget",
                        detail = "${species.displayName} fue curado rápidamente.",
                        timestampMs = now
                    )
                    healed to "¡${species.displayName} curado!"
                }
            }

            ACTION_LIGHTS -> {
                val newLightsOn = !pet.lightsOn
                val updated = pet.copy(
                    lightsOn = newLightsOn,
                    isSleeping = !newLightsOn,
                    sleepDebtMinutes = 0,
                    lastTickEpochMs = now
                )
                repo.logEvent(
                    category = "SLEEP",
                    title = if (newLightsOn) "Luz encendida (Widget)" else "Hora de dormir (Widget)",
                    detail = if (newLightsOn) {
                        "${species.displayName} despertó con energía."
                    } else {
                        "${species.displayName} descansa en la oscuridad."
                    },
                    timestampMs = now
                )
                updated to if (newLightsOn) "¡Buenos días! Luz ON" else "Buenas noches, Zzz..."
            }

            else -> pet to ""
        }
    }

    companion object {
        private const val TAG = "DigiPetWidget"
        const val ACTION_FEED = "com.example.widget.ACTION_FEED"
        const val ACTION_CLEAN = "com.example.widget.ACTION_CLEAN"
        const val ACTION_HEAL = "com.example.widget.ACTION_HEAL"
        const val ACTION_LIGHTS = "com.example.widget.ACTION_LIGHTS"

        private val widgetScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    }
}

object DigiPetWidgetUpdater {

    private val updaterScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    @Volatile
    private var recentFeedbackText: String? = null

    @Volatile
    private var recentFeedbackTimestampMs: Long = 0L

    fun rememberFeedback(message: String, nowMs: Long = System.currentTimeMillis()) {
        recentFeedbackText = message
        recentFeedbackTimestampMs = nowMs
    }

    private fun activeFeedback(explicitFeedback: String?, nowMs: Long): String? {
        if (!explicitFeedback.isNullOrBlank()) return explicitFeedback
        val text = recentFeedbackText
        if (!text.isNullOrBlank() && (nowMs - recentFeedbackTimestampMs) < 5_000L) {
            return text
        }
        return null
    }

    fun updateAllWidgets(context: Context, petOverride: PetStateEntity? = null, feedback: String? = null) {
        val appContext = context.applicationContext
        updaterScope.launch {
            try {
                val pet = petOverride ?: DigiPetRepository(
                    DigiPetDatabase.getInstance(appContext).digiPetDao()
                ).ensureInitialized()
                pushUpdateToAll(appContext, pet, feedback)
            } catch (t: Throwable) {
                Log.e("DigiPetWidget", "Error syncing widgets", t)
            }
        }
    }

    fun pushUpdateToAll(
        context: Context,
        pet: PetStateEntity,
        feedback: String? = null,
        fallbackWidgetId: Int = AppWidgetManager.INVALID_APPWIDGET_ID
    ) {
        val appContext = context.applicationContext
        val manager = AppWidgetManager.getInstance(appContext)
        val component = ComponentName(appContext, DigiPetWidgetProvider::class.java)
        val queriedIds = manager.getAppWidgetIds(component)
        val targetIds = if (queriedIds.isNotEmpty()) {
            queriedIds
        } else if (fallbackWidgetId != AppWidgetManager.INVALID_APPWIDGET_ID) {
            intArrayOf(fallbackWidgetId)
        } else {
            return
        }

        for (id in targetIds) {
            val options = manager.getAppWidgetOptions(id)
            val views = buildRemoteViews(appContext, pet, options, feedback, id)
            manager.updateAppWidget(id, views)
        }
    }

    /**
     * Prompts the Android launcher to pin the DigiPet widget directly onto the home screen (Android 8+).
     */
    fun requestPinWidget(context: Context): Boolean {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) return false
        val appContext = context.applicationContext
        val manager = AppWidgetManager.getInstance(appContext)
        if (!manager.isRequestPinAppWidgetSupported) return false
        val provider = ComponentName(appContext, DigiPetWidgetProvider::class.java)
        return manager.requestPinAppWidget(provider, null, null)
    }

    fun buildRemoteViews(
        context: Context,
        pet: PetStateEntity,
        options: Bundle?,
        feedbackMessage: String?,
        appWidgetId: Int = AppWidgetManager.INVALID_APPWIDGET_ID
    ): RemoteViews {
        val appContext = context.applicationContext
        val views = RemoteViews(appContext.packageName, R.layout.widget_digipet)
        val now = System.currentTimeMillis()
        val species = CareEvolutionEngine.speciesOf(pet)
        val theme = ShellTheme.fromId(pet.shellThemeId)

        // 1. Dynamic shell casing theme synced with active V-Pet theme
        val shellDrawable = when (theme) {
            ShellTheme.CRIMSON_BRICK -> R.drawable.widget_shell_crimson
            ShellTheme.CLASSIC_STEEL -> R.drawable.widget_shell_steel
            ShellTheme.DIGITAL_COBALT -> R.drawable.widget_shell_cobalt
        }
        views.setInt(R.id.widget_root_shell, "setBackgroundResource", shellDrawable)

        // 2. Status LED & header
        val needsAttention = CareEvolutionEngine.needsAttention(pet)
        val ledRes = when {
            pet.pendingEvolution -> R.drawable.widget_led_amber
            needsAttention -> R.drawable.widget_led_red
            else -> R.drawable.widget_led_green
        }
        views.setImageViewResource(R.id.widget_status_led, ledRes)
        views.setTextViewText(
            R.id.widget_pet_title,
            "${species.displayName.uppercase()} • ${species.stage.displayName.uppercase()}"
        )
        val isSad = CareEvolutionEngine.isSad(pet)
        val badgeText = when {
            pet.pendingEvolution -> "¡EVOL!"
            pet.isSick -> "ENFERMO"
            pet.poopCount > 0 -> "BAÑO:${pet.poopCount}"
            pet.isSleeping -> "ZZZ"
            isSad -> "TRISTE"
            else -> "VER.1"
        }
        views.setTextViewText(R.id.widget_badge_alert, badgeText)

        // 3. Crisp pixel-art Color LCD Bitmap
        val lcdBitmap = WidgetLcdRenderer.renderLcdBitmap(pet)
        views.setImageViewBitmap(R.id.widget_lcd_image, lcdBitmap)

        // 4. Vitals & live status message (preserving recent action feedback)
        views.setTextViewText(R.id.widget_hunger_text, "HAMBRE  ${meterBar(pet.hunger, 4)}")
        views.setTextViewText(R.id.widget_strength_text, "FUERZA  ${meterBar(pet.strength, 4)}")

        val resolvedFeedback = activeFeedback(feedbackMessage, now)
        val statusLine = resolvedFeedback ?: when {
            pet.pendingEvolution && species == DigimonSpecies.DIGITAMA -> "¡Listo! Pulsa ECLOSIÓN para nacer"
            pet.pendingEvolution -> "¡Listo para evolucionar! Toca LCD"
            species == DigimonSpecies.DIGITAMA -> "Pulsa CALOR para acelerar el huevo"
            pet.isSick -> "¡Enfermo! Pulsa CURAR ahora"
            pet.poopCount >= 3 -> "¡Muchos desechos! Pulsa LIMPIAR"
            pet.hunger == 0 -> "¡Tiene hambre! Pulsa COMER"
            isSad -> "¡Está triste! Cuida sus stats"
            pet.isSleeping -> "Durmiendo tranquilo • Pulsa LUZ"
            else -> "Sano y activo • Toca para jugar"
        }
        views.setTextViewText(R.id.widget_status_line, statusLine)

        // 5. Resizable 4x3 expanded telemetry section (shown when minHeight >= 165dp)
        val minHeightDp = options?.getInt(AppWidgetManager.OPTION_APPWIDGET_MIN_HEIGHT, 0) ?: 0
        val showExpanded = minHeightDp >= 165
        views.setViewVisibility(
            R.id.widget_expanded_section,
            if (showExpanded) View.VISIBLE else View.GONE
        )
        if (showExpanded) {
            val age = CareEvolutionEngine.ageDays(pet.bornAtEpochMs, now)
            val power = CareEvolutionEngine.effectivePower(pet)
            val evoPct = (CareEvolutionEngine.evolutionProgress(pet, now) * 100f).toInt()
            val evoBlocks = (evoPct / 10).coerceIn(0, 10)
            views.setTextViewText(R.id.widget_extra_age_weight, "EDAD: ${age}D • ${pet.weight}G")
            views.setTextViewText(R.id.widget_extra_power_mistakes, "$power DP • FALLOS: ${pet.careMistakesStage}")
            val evoText = if (species.canEvolveFurther()) {
                "EVOLUCIÓN: $evoPct%  ${meterBar(evoBlocks, 10)}"
            } else {
                "ETAPA DEFINITIVA ALCANZADA ★"
            }
            views.setTextViewText(R.id.widget_evolution_progress_text, evoText)
        }

        // 6. Dynamic button labels
        val feedLabel = when {
            species == DigimonSpecies.DIGITAMA && pet.pendingEvolution -> "ECLOSIÓN"
            species == DigimonSpecies.DIGITAMA -> "CALOR"
            else -> "COMER"
        }
        views.setTextViewText(R.id.widget_btn_feed, feedLabel)
        views.setTextViewText(R.id.widget_btn_lights, if (pet.lightsOn) "LUZ ON" else "LUZ OFF")

        // 7. Wire click intents: tapping LCD/header opens app; 4 quick buttons execute explicit foreground broadcasts
        val openAppIntent = Intent(appContext, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
        }
        val openAppPending = PendingIntent.getActivity(
            appContext,
            100,
            openAppIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        views.setOnClickPendingIntent(R.id.widget_header_open_app, openAppPending)
        views.setOnClickPendingIntent(R.id.widget_lcd_container, openAppPending)

        views.setOnClickPendingIntent(
            R.id.widget_btn_feed,
            actionPendingIntent(appContext, DigiPetWidgetProvider.ACTION_FEED, 201, appWidgetId)
        )
        views.setOnClickPendingIntent(
            R.id.widget_btn_clean,
            actionPendingIntent(appContext, DigiPetWidgetProvider.ACTION_CLEAN, 202, appWidgetId)
        )
        views.setOnClickPendingIntent(
            R.id.widget_btn_heal,
            actionPendingIntent(appContext, DigiPetWidgetProvider.ACTION_HEAL, 203, appWidgetId)
        )
        views.setOnClickPendingIntent(
            R.id.widget_btn_lights,
            actionPendingIntent(appContext, DigiPetWidgetProvider.ACTION_LIGHTS, 204, appWidgetId)
        )

        return views
    }

    private fun actionPendingIntent(
        context: Context,
        action: String,
        reqCode: Int,
        appWidgetId: Int
    ): PendingIntent {
        val intent = Intent(context, DigiPetWidgetProvider::class.java).apply {
            this.action = action
            setPackage(context.packageName)
            putExtra(AppWidgetManager.EXTRA_APPWIDGET_ID, appWidgetId)
            addFlags(Intent.FLAG_RECEIVER_FOREGROUND)
        }
        return PendingIntent.getBroadcast(
            context,
            reqCode,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
    }

    private fun meterBar(filled: Int, total: Int): String {
        val clamped = filled.coerceIn(0, total)
        return "■".repeat(clamped) + "□".repeat(total - clamped)
    }
}
