package com.example

import android.appwidget.AppWidgetManager
import android.content.Context
import android.content.Intent
import android.widget.Button
import android.widget.FrameLayout
import android.widget.TextView
import androidx.test.core.app.ApplicationProvider
import com.example.data.DigiPetDatabase
import com.example.data.DigiPetRepository
import com.example.data.PetStateEntity
import com.example.model.DigimonSpecies
import com.example.widget.DigiPetWidgetProvider
import com.example.widget.DigiPetWidgetUpdater
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class DigiPetWidgetRobolectricTest {

    @Test
    fun widgetButtonsAreClickableAndMutatePetState() = runBlocking {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val db = DigiPetDatabase.getInstance(context)
        val repo = DigiPetRepository(db.digiPetDao())

        val now = System.currentTimeMillis()
        val initialAgumon = PetStateEntity(
            id = 1,
            speciesName = DigimonSpecies.AGUMON.name,
            bornAtEpochMs = now - 60_000L,
            stageEnteredAtEpochMs = now - 60_000L,
            lastTickEpochMs = now,
            hunger = 2,
            strength = 2,
            weight = 20,
            poopCount = 2,
            isSick = true,
            lightsOn = true,
            isSleeping = false
        )
        repo.savePetState(initialAgumon)

        // Verify RemoteViews inflates cleanly with clickable Buttons and live data
        val remoteViews = DigiPetWidgetUpdater.buildRemoteViews(
            context = context,
            pet = initialAgumon,
            options = null,
            feedbackMessage = null,
            appWidgetId = 42
        )
        val parent = FrameLayout(context)
        val inflated = remoteViews.apply(context, parent)

        val feedBtn = inflated.findViewById<Button>(R.id.widget_btn_feed)
        val cleanBtn = inflated.findViewById<Button>(R.id.widget_btn_clean)
        val healBtn = inflated.findViewById<Button>(R.id.widget_btn_heal)
        val lightsBtn = inflated.findViewById<Button>(R.id.widget_btn_lights)
        val titleText = inflated.findViewById<TextView>(R.id.widget_pet_title)

        assertNotNull(feedBtn)
        assertNotNull(cleanBtn)
        assertNotNull(healBtn)
        assertNotNull(lightsBtn)
        assertTrue(feedBtn.isClickable)
        assertTrue(cleanBtn.isClickable)
        assertTrue(healBtn.isClickable)
        assertTrue(lightsBtn.isClickable)
        assertTrue(titleText.text.toString().contains("AGUMON"))

        // Trigger all 4 widget broadcasts through DigiPetWidgetProvider.onReceive
        val provider = DigiPetWidgetProvider()

        provider.onReceive(context, Intent(DigiPetWidgetProvider.ACTION_FEED).apply {
            putExtra(AppWidgetManager.EXTRA_APPWIDGET_ID, 42)
        })
        Thread.sleep(250L)
        assertEquals(3, db.digiPetDao().getPetStateOnce()?.hunger)

        provider.onReceive(context, Intent(DigiPetWidgetProvider.ACTION_CLEAN).apply {
            putExtra(AppWidgetManager.EXTRA_APPWIDGET_ID, 42)
        })
        Thread.sleep(250L)
        assertEquals(0, db.digiPetDao().getPetStateOnce()?.poopCount)

        provider.onReceive(context, Intent(DigiPetWidgetProvider.ACTION_HEAL).apply {
            putExtra(AppWidgetManager.EXTRA_APPWIDGET_ID, 42)
        })
        Thread.sleep(250L)
        assertFalse(db.digiPetDao().getPetStateOnce()?.isSick ?: true)

        provider.onReceive(context, Intent(DigiPetWidgetProvider.ACTION_LIGHTS).apply {
            putExtra(AppWidgetManager.EXTRA_APPWIDGET_ID, 42)
        })
        Thread.sleep(250L)
        val afterLights = db.digiPetDao().getPetStateOnce()
        assertFalse(afterLights?.lightsOn ?: true)
        assertTrue(afterLights?.isSleeping ?: false)
    }
}
