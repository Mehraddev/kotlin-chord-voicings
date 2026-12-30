/*
 * This file is part of Kotlin Chord Voicings.
 * Copyright (c) Mehraddev 2026.
 *
 * This Source Code Form is subject to the terms of the Mozilla Public License, v. 2.0.
 * If a copy of the MPL was not distributed with this file, You can obtain one at
 * https://mozilla.org/MPL/2.0/.
 */
package com.pandulapeter.campfire.chordpro.voicings

import com.pandulapeter.campfire.chordpro.chords.ChordProChords
import com.pandulapeter.campfire.chordpro.model.ChordTuning
import com.pandulapeter.campfire.chordpro.model.ChordVoicing
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs
import kotlin.test.assertNotNull
import kotlin.test.assertTrue

class ChordVoicingsTest {

    @Test
    fun `default guitar shape can be parsed and stored as fret positions`() {
        val chord = assertNotNull(ChordProChords.parse("C"))
        val shape = assertIs<ChordVoicing.Fretted>(ChordVoicings.default(chord, ChordTuning.GUITAR))

        assertEquals(listOf<Int?>(null, 3, 2, 0, 1, 0), shape.frets)
        assertEquals("x 3 2 0 1 0", ChordVoicings.write(shape))
    }

    @Test
    fun `all guitar shapes include the preferred shape and alternatives`() {
        val chord = assertNotNull(ChordProChords.parse("C"))
        val preferred = assertNotNull(ChordVoicings.default(chord, ChordTuning.GUITAR))
        val shapes = ChordVoicings.all(chord, ChordTuning.GUITAR)

        assertEquals(preferred, shapes.first())
        assertTrue(shapes.size > 1)
    }

    @Test
    fun `default ukulele shape uses tuning specific voicings`() {
        val chord = assertNotNull(ChordProChords.parse("C"))
        val shape = assertIs<ChordVoicing.Fretted>(ChordVoicings.default(chord, ChordTuning.UKULELE))

        assertEquals("0 0 0 3", ChordVoicings.write(shape))
    }
}
