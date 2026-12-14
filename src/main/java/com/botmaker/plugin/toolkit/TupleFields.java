// SPDX-FileCopyrightText: 2026 LiQiyeDev
// SPDX-License-Identifier: PolyForm-Noncommercial-1.0.0

package com.botmaker.plugin.toolkit;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * The rules behind {@link Modals#tuple}, kept apart from its widgets so they are tested with no JavaFX: what a
 * paste means, how far a step goes, and what a rectangle's numbers imply.
 */
final class TupleFields {

    private static final Pattern WHOLE = Pattern.compile("-?\\d+");

    private TupleFields() {
    }

    /**
     * {@code text} as every number of a tuple at once — {@code "120, 340"}, {@code "new Rect(10, 20, 30, 40)"}
     * — when it holds exactly {@code arity} whole numbers and more than one. A single number is somebody
     * typing into one field, not a paste of the whole value.
     */
    static Optional<int[]> paste(String text, int arity) {
        if (text == null || arity < 2) return Optional.empty();
        List<Integer> found = new ArrayList<>();
        Matcher m = WHOLE.matcher(text);
        while (m.find()) {
            try {
                found.add(Integer.parseInt(m.group()));
            } catch (NumberFormatException e) {
                return Optional.empty();
            }
        }
        if (found.size() != arity) return Optional.empty();
        return Optional.of(found.stream().mapToInt(Integer::intValue).toArray());
    }

    /** One step of an arrow, a wheel notch or a ▲/▼: one pixel, or ten with Shift. */
    static int step(int value, int direction, boolean shift) {
        return value + Integer.signum(direction) * (shift ? 10 : 1);
    }

    /**
     * How a preview {@code width}×{@code height} shows {@code space}, the parts a pick's numbers are in (a desktop's
     * monitors): all of them fitted whole, in proportion, centred. Empty for no space: the preview then has only the
     * numbers to go by.
     */
    static Optional<Fit> fit(List<Region> space, double width, double height) {
        if (space == null || space.isEmpty()) return Optional.empty();
        int minX = space.stream().mapToInt(Region::x).min().orElseThrow();
        int minY = space.stream().mapToInt(Region::y).min().orElseThrow();
        int maxX = space.stream().mapToInt(r -> r.x() + r.width()).max().orElseThrow();
        int maxY = space.stream().mapToInt(r -> r.y() + r.height()).max().orElseThrow();
        double scale = Math.min((width - 2) / Math.max(1, maxX - minX), (height - 2) / Math.max(1, maxY - minY));
        double dx = (width - (maxX - minX) * scale) / 2 - minX * scale;
        double dy = (height - (maxY - minY) * scale) / 2 - minY * scale;
        return Optional.of(new Fit(scale, dx, dy));
    }

    /** A space laid on a preview: a number of the space times {@code scale}, plus the offset. */
    record Fit(double scale, double dx, double dy) {
        double x(double spaceX) {
            return dx + spaceX * scale;
        }

        double y(double spaceY) {
            return dy + spaceY * scale;
        }
    }

    /** What a rectangle's four numbers imply — where it ends — or nothing for a point or a size. */
    static String readout(int[] values) {
        if (values == null || values.length != 4) return "";
        return "right " + (values[0] + values[2]) + " · bottom " + (values[1] + values[3]);
    }
}
