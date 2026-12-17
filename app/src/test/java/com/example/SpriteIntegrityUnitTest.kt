package com.example

import com.example.data.PetStateEntity
import com.example.engine.CareEvolutionEngine
import com.example.model.DigimonSpecies
import com.example.model.RivalDigimon
import com.example.sprites.RivalsAndItemSprites
import com.example.sprites.SpritePose
import com.example.sprites.SpriteRegistry
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class SpriteIntegrityUnitTest {

    @Test
    fun allDigimonSpeciesAndPoses_areExact24x24_withValidPalettes() {
        for (species in DigimonSpecies.entries) {
            for (pose in SpritePose.entries) {
                val sprite = SpriteRegistry.getSpeciesSprite(species, pose)
                assertEquals(
                    "${species.name} / ${pose.name} should have height 24",
                    24,
                    sprite.height
                )
                assertEquals(
                    "${species.name} / ${pose.name} should have width 24",
                    24,
                    sprite.width
                )

                var opaquePixelCount = 0
                sprite.rows.forEachIndexed { rowIndex, row ->
                    assertEquals(
                        "${species.name} / ${pose.name} row $rowIndex length mismatch",
                        24,
                        row.length
                    )
                    row.forEachIndexed { colIndex, ch ->
                        if (ch != '.' && ch != ' ') {
                            opaquePixelCount++
                            assertTrue(
                                "${species.name} / ${pose.name} unmapped char '$ch' at ($colIndex,$rowIndex)",
                                sprite.palette.containsKey(ch)
                            )
                        }
                    }
                }
                assertTrue(
                    "${species.name} / ${pose.name} must contain visible pixels",
                    opaquePixelCount >= 40
                )
            }
        }
    }

    @Test
    fun allNonEggDigimon_haveDistinctPosesForAnimations() {
        val animatedSpecies = DigimonSpecies.entries.filter { it != DigimonSpecies.DIGITAMA }
        for (species in animatedSpecies) {
            val idle1 = SpriteRegistry.getSpeciesSprite(species, SpritePose.IDLE_1).rows
            val idle2 = SpriteRegistry.getSpeciesSprite(species, SpritePose.IDLE_2).rows
            val happy = SpriteRegistry.getSpeciesSprite(species, SpritePose.HAPPY).rows
            val eat = SpriteRegistry.getSpeciesSprite(species, SpritePose.EAT).rows
            val attack = SpriteRegistry.getSpeciesSprite(species, SpritePose.ATTACK).rows
            val sleep = SpriteRegistry.getSpeciesSprite(species, SpritePose.SLEEP).rows
            val sad = SpriteRegistry.getSpeciesSprite(species, SpritePose.SAD).rows
            val sick = SpriteRegistry.getSpeciesSprite(species, SpritePose.SICK).rows

            assertNotEquals("${species.name}: IDLE_2 must differ from IDLE_1", idle1, idle2)
            assertNotEquals("${species.name}: HAPPY must differ from IDLE_1", idle1, happy)
            assertNotEquals("${species.name}: EAT must differ from IDLE_1", idle1, eat)
            assertNotEquals("${species.name}: ATTACK must differ from IDLE_1", idle1, attack)
            assertNotEquals("${species.name}: SLEEP must differ from IDLE_1", idle1, sleep)
            assertNotEquals("${species.name}: SAD must differ from IDLE_1", idle1, sad)
            assertNotEquals("${species.name}: SICK must differ from IDLE_1", idle1, sick)
            assertNotEquals("${species.name}: SLEEP must differ from SAD", sleep, sad)
            assertNotEquals("${species.name}: SAD must differ from SICK", sad, sick)
        }
    }

    @Test
    fun allRivalsAndPoses_areExact24x24_withValidPalettesAndDistinctPoses() {
        for (rival in RivalDigimon.entries) {
            for (pose in SpritePose.entries) {
                val sprite = RivalsAndItemSprites.rivalPose(rival, pose)
                assertEquals("${rival.name} / ${pose.name} should have height 24", 24, sprite.height)
                assertEquals("${rival.name} / ${pose.name} should have width 24", 24, sprite.width)

                var opaquePixelCount = 0
                sprite.rows.forEachIndexed { rowIndex, row ->
                    assertEquals("${rival.name} / ${pose.name} row $rowIndex length mismatch", 24, row.length)
                    row.forEachIndexed { colIndex, ch ->
                        if (ch != '.' && ch != ' ') {
                            opaquePixelCount++
                            assertTrue(
                                "${rival.name} / ${pose.name} unmapped char '$ch' at ($colIndex,$rowIndex)",
                                sprite.palette.containsKey(ch)
                            )
                        }
                    }
                }
                assertTrue("${rival.name} / ${pose.name} must contain visible pixels", opaquePixelCount >= 40)
            }

            val idle1 = RivalsAndItemSprites.rivalPose(rival, SpritePose.IDLE_1).rows
            for (pose in SpritePose.entries.filter { it != SpritePose.IDLE_1 }) {
                assertNotEquals(
                    "${rival.name}: ${pose.name} must differ from IDLE_1",
                    idle1,
                    RivalsAndItemSprites.rivalPose(rival, pose).rows
                )
            }
            assertEquals(
                "${rival.name}: rival(attackPose = true) must return ATTACK pose",
                RivalsAndItemSprites.rivalPose(rival, SpritePose.ATTACK).rows,
                RivalsAndItemSprites.rival(rival, true).rows
            )
            assertEquals(
                "${rival.name}: rival(attackPose = false) must return IDLE_1 pose",
                idle1,
                RivalsAndItemSprites.rival(rival, false).rows
            )
        }
    }

    @Test
    fun emotionFxSprites_haveConsistentRowsAndValidPalettes() {
        val fxSprites = listOf(
            "happyHeart" to RivalsAndItemSprites.happyHeart,
            "happySparkle" to RivalsAndItemSprites.happySparkle,
            "sadCloudFrame1" to RivalsAndItemSprites.sadCloudFrame1,
            "sadCloudFrame2" to RivalsAndItemSprites.sadCloudFrame2,
            "sadTeardrop" to RivalsAndItemSprites.sadTeardrop,
            "skullSprite" to RivalsAndItemSprites.skullSprite,
            "syringeSprite" to RivalsAndItemSprites.syringeSprite,
            "fireballBig" to RivalsAndItemSprites.fireballSprite(androidx.compose.ui.graphics.Color(0xFFFF7043), true),
            "fireballSmall" to RivalsAndItemSprites.fireballSprite(androidx.compose.ui.graphics.Color(0xFFFF7043), false)
        )
        for ((name, sprite) in fxSprites) {
            assertTrue("$name must be non-empty", sprite.rows.isNotEmpty())
            val expectedW = sprite.rows.first().length
            sprite.rows.forEachIndexed { idx, row ->
                assertEquals("$name row $idx width mismatch", expectedW, row.length)
                row.forEach { ch ->
                    if (ch != '.' && ch != ' ') {
                        assertTrue("$name unmapped char '$ch'", sprite.palette.containsKey(ch))
                    }
                }
            }
        }
    }

    @Test
    fun careEvolutionEngine_sadStateAndPosePriority_workCorrectly() {
        val now = 1_700_000_000_000L
        val healthyAgumon = PetStateEntity(
            speciesName = DigimonSpecies.AGUMON.name,
            bornAtEpochMs = now,
            stageEnteredAtEpochMs = now,
            lastTickEpochMs = now,
            hunger = 3,
            strength = 3,
            poopCount = 0,
            isSick = false,
            isSleeping = false,
            lightsOn = true
        )

        assertFalse(CareEvolutionEngine.isSad(healthyAgumon))
        assertEquals(SpritePose.IDLE_1, CareEvolutionEngine.resolveHomePose(healthyAgumon, 0))
        assertEquals(SpritePose.IDLE_2, CareEvolutionEngine.resolveHomePose(healthyAgumon, 1))

        // Low hunger triggers SAD
        val hungryAgumon = healthyAgumon.copy(hunger = 1)
        assertTrue(CareEvolutionEngine.isSad(hungryAgumon))
        assertEquals(SpritePose.SAD, CareEvolutionEngine.resolveHomePose(hungryAgumon, 0))

        // Zero strength triggers SAD
        val weakAgumon = healthyAgumon.copy(strength = 0)
        assertTrue(CareEvolutionEngine.isSad(weakAgumon))
        assertEquals(SpritePose.SAD, CareEvolutionEngine.resolveHomePose(weakAgumon, 1))

        // 3+ poop triggers SAD
        val messyAgumon = healthyAgumon.copy(poopCount = 3)
        assertTrue(CareEvolutionEngine.isSad(messyAgumon))
        assertEquals(SpritePose.SAD, CareEvolutionEngine.resolveHomePose(messyAgumon, 0))

        // Sleep takes priority over SAD
        val sleepingHungry = hungryAgumon.copy(isSleeping = true, lightsOn = false)
        assertFalse(CareEvolutionEngine.isSad(sleepingHungry))
        assertEquals(SpritePose.SLEEP, CareEvolutionEngine.resolveHomePose(sleepingHungry, 0))

        // Sick takes priority over SAD
        val sickHungry = hungryAgumon.copy(isSick = true)
        assertFalse(CareEvolutionEngine.isSad(sickHungry))
        assertEquals(SpritePose.SICK, CareEvolutionEngine.resolveHomePose(sickHungry, 0))

        // Temporary override pose (e.g. HAPPY after feeding) takes highest priority
        assertEquals(
            SpritePose.HAPPY,
            CareEvolutionEngine.resolveHomePose(hungryAgumon, 0, overridePose = SpritePose.HAPPY)
        )

        // Digitama is never SAD
        val digitama = healthyAgumon.copy(speciesName = DigimonSpecies.DIGITAMA.name, hunger = 0, strength = 0)
        assertFalse(CareEvolutionEngine.isSad(digitama))
    }
}
