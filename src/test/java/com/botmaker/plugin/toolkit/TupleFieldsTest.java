// SPDX-FileCopyrightText: 2026 LiQiyeDev
// SPDX-License-Identifier: PolyForm-Noncommercial-1.0.0

package com.botmaker.plugin.toolkit;

import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TupleFieldsTest {

    @Test
    void aPasteOfAllTheNumbersFillsEveryField() {
        assertArrayEquals(new int[] {120, 340}, TupleFields.paste("120, 340", 2).orElseThrow());
        assertArrayEquals(new int[] {10, 20, 30, 40}, TupleFields.paste("new Rect(10, 20, 30, 40)", 4).orElseThrow());
        assertArrayEquals(new int[] {-5, 7}, TupleFields.paste("x=-5 y=7", 2).orElseThrow());
    }

    /** Two monitors side by side, as the SDK reports a desktop: HDMI 1920×1080 at (0, 215), eDP 2592×1458 at (1921, 0). */
    private static final java.util.List<Region> DESKTOP =
            java.util.List.of(new Region(0, 215, 1920, 1080), new Region(1921, 0, 2592, 1458));

    @Test
    void aPointIsPreviewedWhereItIsOnTheSpaceNotAgainstItsOwnNumbers() {
        TupleFields.Fit fit = TupleFields.fit(DESKTOP, 180, 120).orElseThrow();

        // (10, 0) is at the desktop's left edge: before 2026-12-14 the preview drew it 80% of the way across.
        assertTrue(fit.x(10) < 5, "x=10 is near the left: " + fit.x(10));
        assertEquals(fit.x(0) + 4513 * fit.scale(), fit.x(4513), 1e-9, "the desktop's whole width fits");
        assertTrue(fit.x(4513) <= 180 && fit.y(1458) <= 120, "the whole space is inside the preview");
        assertEquals(fit.scale() * 1920, fit.x(1920) - fit.x(0), 1e-9, "kept in proportion");
    }

    @Test
    void noSpaceDrawsTheNumbersAlone() {
        assertEquals(Optional.empty(), TupleFields.fit(java.util.List.of(), 180, 120));
    }

    @Test
    void oneNumberOrTheWrongCountIsNotAPaste() {
        assertEquals(Optional.empty(), TupleFields.paste("120", 2), "a single number is typing, not a paste");
        assertEquals(Optional.empty(), TupleFields.paste("1, 2, 3", 2));
        assertEquals(Optional.empty(), TupleFields.paste("", 2));
    }

    @Test
    void aStepIsOneOrTenWithShift() {
        assertEquals(6, TupleFields.step(5, 1, false));
        assertEquals(-5, TupleFields.step(5, -1, true));
    }

    @Test
    void aRectangleSaysWhereItEnds() {
        assertEquals("right 40 · bottom 60", TupleFields.readout(new int[] {10, 20, 30, 40}));
        assertTrue(TupleFields.readout(new int[] {10, 20}).isEmpty(), "a point or a size has nothing derived");
    }
}
