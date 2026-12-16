package com.example.widget

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.Bundle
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
        val pendingResult = goAsync()
        widgetScope.launch {
            try {
                val repo = DigiPetRepository(DigiPetDatabase.getInstance(context).digiPetDao())
                val pet = repo.ensureInitialized()
                val sim = CareEvolutionEngine.simulateElapsedTime(pet, System.currentTimeMillis())
                val latest = sim.updatedState
                if (latest != pet) {
                    repo.savePetState(latest)
                }
                for (id in appWidgetIds) {
                    val options = appWidgetManager.getAppWidgetOptions(id)
                    val views = DigiPetWidgetUpdater.buildRemoteViews(
                        context = context,
                        pet = latest,
                        options = options,
                        feedbackMessage = null
                    )
                    appWidgetManager.updateAppWidget(id, views)
                }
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
        val pendingResult = goAsync()
        widgetScope.launch {
            try {
                val repo = DigiPetRepository(DigiPetDatabase.getInstance(context).digiPetDao())
                val pet = repo.ensureInitialized()
                val views = DigiPetWidgetUpdater.buildRemoteViews(
                    context = context,
                    pet = pet,
                    options = newOptions,
                    feedbackMessage = null
                )
                appWidgetManager.updateAppWidget(appWidgetId, views)
            } finally {
                pendingResult.finish()
            }
        }
    }

    override fun onReceive(context: Context, intent: Intent) {
        super.onReceive(context, intent)
        val action = intent.action ?: return
        if (action !in setOf(ACTION_FEED, ACTION_CLEAN, ACTION_HEAL, ACTION_LIGHTS)) return

        val pendingResult = goAsync()
        widgetScope.launch {
            try {
                val repo = DigiPetRepository(DigiPetDatabase.getInstance(context).digiPetDao())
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
                repo.savePetState(updatedPet)
                DigiPetWidgetUpdater.pushUpdateToAll(context, updatedPet, feedback)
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
                val warmed = pet.copy(
                    carePointsStage = pet.carePointsStage + 1,
                    lastTickEpochMs = now
                )
                val ready = CareEvolutionEngine.evolutionProgress(warmed, now) >= 1f
                warmed.copy(pendingEvolution = warmed.pendingEvolution || ready) to
                    if (ready) "¡Digitama listo! Abre para eclosionar" else "¡Calor dado al Digitama!"
            } else {
                pet to "Toca la pantalla para cuidar tu Digitama"
            }
        }

        if (pet.isSleeping && action != ACTION_LIGHTS) {
            return pet to "Zzz... Enciende la luz primero"
        }

        return when (action) {
            ACTION_FEED -> {
                if (pet.hunger >= 4) {
                    pet to "${species.displayName} ya está lleno"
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
                    finalPet to if (ready) "¡Evolución lista! Abre DigiPet" else "¡Carne dada! +1 Hambre"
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
                cleaned to if (hadPoop) "¡Visor limpio!" else "Todo está reluciente"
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
                updated to if (newLightsOn) "¡Buenos días!" else "Buenas noches, Zzz..."
            }

            else -> pet to ""
        }
    }

    companion object {
        const val ACTION_FEED = "com.example.widget.ACTION_FEED"
        const val ACTION_CLEAN = "com.example.widget.ACTION_CLEAN"
        const val ACTION_HEAL = "com.example.widget.ACTION_HEAL"
        const val ACTION_LIGHTS = "com.example.widget.ACTION_LIGHTS"

        private val widgetScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    }
}

object DigiPetWidgetUpdater {

    private val updaterScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    fun updateAllWidgets(context: Context, petOverride: PetStateEntity? = null, feedback: String? = null) {
        val appContext = context.applicationContext
        updaterScope.launch {
            val pet = petOverride ?: DigiPetRepository(
                DigiPetDatabase.getInstance(appContext).digiPetDao()
            ).ensureInitialized()
            pushUpdateToAll(appContext, pet, feedback)
        }
    }

    fun pushUpdateToAll(context: Context, pet: PetStateEntity, feedback: String? = null) {
        val manager = AppWidgetManager.getInstance(context)
        val component = ComponentName(context, DigiPetWidgetProvider::class.java)
        val ids = manager.getAppWidgetIds(component)
        if (ids.isEmpty()) return

        for (id in ids) {
            val options = manager.getAppWidgetOptions(id)
            val views = buildRemoteViews(context, pet, options, feedback)
            manager.updateAppWidget(id, views)
        }
    }

    /**
     * Prompts the Android launcher to pin the DigiPet widget directly onto the home screen (Android 8+).
     * Returns true if the pin prompt was launched, or false if the launcher requires manual addition.
     */
    fun requestPinWidget(context: Context): Boolean {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) return false
        val manager = AppWidgetManager.getInstance(context)
        if (!manager.isRequestPinAppWidgetSupported) return false
        val provider = ComponentName(context, DigiPetWidgetProvider::class.java)
        return manager.requestPinAppWidget(provider, null, null)
    }

    fun buildRemoteViews(
        context: Context,
        pet: PetStateEntity,
        options: Bundle?,
        feedbackMessage: String?
    ): RemoteViews {
        val views = RemoteViews(context.packageName, R.layout.widget_digipet)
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
        val badgeText = when {
            pet.pendingEvolution -> "¡EVOL!"
            pet.isSick -> "ENFERMO"
            pet.poopCount > 0 -> "BAÑO:${pet.poopCount}"
            pet.isSleeping -> "ZZZ"
            else -> "VER.1"
        }
        views.setTextViewText(R.id.widget_badge_alert, badgeText)

        // 3. Crisp pixel-art Color LCD Bitmap
        val lcdBitmap = WidgetLcdRenderer.renderLcdBitmap(pet)
        views.setImageViewBitmap(R.id.widget_lcd_image, lcdBitmap)

        // 4. Vitals & live status message
        views.setTextViewText(R.id.widget_hunger_text, "HAMBRE  ${meterBar(pet.hunger, 4)}")
        views.setTextViewText(R.id.widget_strength_text, "FUERZA  ${meterBar(pet.strength, 4)}")

        val statusLine = feedbackMessage ?: when {
            pet.pendingEvolution && species == DigimonSpecies.DIGITAMA -> "¡Listo para eclosionar! Toca para abrir"
            pet.pendingEvolution -> "¡Listo para evolucionar! Toca para abrir"
            species == DigimonSpecies.DIGITAMA -> "Pulsa COMER para dar calor al huevo"
            pet.isSick -> "¡Enfermo! Pulsa CURAR ahora"
            pet.poopCount >= 3 -> "¡Muchos desechos! Pulsa LIMPIAR"
            pet.hunger == 0 -> "¡Tiene hambre! Pulsa COMER"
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

        // 6. Dynamic Light button label
        views.setTextViewText(R.id.widget_btn_lights, if (pet.lightsOn) "LUZ ON" else "LUZ OFF")

        // 7. Wire click intents: tapping LCD/header opens app; 4 quick buttons execute directly
        val openAppIntent = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
        }
        val openAppPending = PendingIntent.getActivity(
            context,
            100,
            openAppIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        views.setOnClickPendingIntent(R.id.widget_header_open_app, openAppPending)
        views.setOnClickPendingIntent(R.id.widget_lcd_container, openAppPending)

        views.setOnClickPendingIntent(
            R.id.widget_btn_feed,
            actionPendingIntent(context, DigiPetWidgetProvider.ACTION_FEED, 201)
        )
        views.setOnClickPendingIntent(
            R.id.widget_btn_clean,
            actionPendingIntent(context, DigiPetWidgetProvider.ACTION_CLEAN, 202)
        )
        views.setOnClickPendingIntent(
            R.id.widget_btn_heal,
            actionPendingIntent(context, DigiPetWidgetProvider.ACTION_HEAL, 203)
        )
        views.setOnClickPendingIntent(
            R.id.widget_btn_lights,
            actionPendingIntent(context, DigiPetWidgetProvider.ACTION_LIGHTS, 204)
        )

        return views
    }

    private fun actionPendingIntent(context: Context, action: String, reqCode: Int): PendingIntent {
        val intent = Intent(context, DigiPetWidgetProvider::class.java).apply {
            this.action = action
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
