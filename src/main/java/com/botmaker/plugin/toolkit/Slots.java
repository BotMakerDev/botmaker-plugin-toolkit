// SPDX-FileCopyrightText: 2026 LiQiyeDev
// SPDX-License-Identifier: PolyForm-Noncommercial-1.0.0

package com.botmaker.plugin.toolkit;

import com.botmaker.plugin.api.slot.ValueContext;

/**
 * The value as it is written, for the one case a typed value cannot answer: an expression nothing can
 * decode.
 *
 * <p>Two methods, and they are the whole of what a plugin still needs from source text: showing it. A
 * hand-written initializer, a variable, {@code target.center()}, a constant from elsewhere — {@link ValueContext#value}
 * answers empty for each, and the honest thing an editor does then is <b>show what the author wrote</b>
 * rather than overwrite it with a default. That needs the text.
 *
 * <h2>What was here until 2026-09-22, and why none of it is</h2>
 *
 * <p>Ten methods, eight of them deleted: {@code ints}, {@code literal} and {@code isNumber} (two of the
 * project's three numeric-literal strippers), {@code holdsNumbers}, {@code stringLiteral} (a weaker
 * {@code Source.stringValue}), {@code quote}, {@code writeConstructor}, {@code write} and
 * {@code writeText}. {@code arguments} survived, narrowed to the enclosing call, until 2026-09-23.
 *
 * <p>They existed because {@link ValueContext} handed over a {@code String} of Java, so every plugin that
 * wanted a typed value parsed it — and parsed it slightly differently from the host and from each other.
 * A value crosses as a value now, so there is one reader and it is the host's.
 *
 * <p><b>{@code holdsNumbers} is deliberately not reimplemented.</b> "Is this value numbers at all, or is it
 * {@code target.center()}" is exactly "did {@link ValueContext#value} answer", asked by the thing that
 * actually knows. The old one required {@code startsWith("new ")}, so {@code Point.of(1, 2)} read as
 * not-numbers and a pill showed raw source for a value it could have labelled.
 */
public final class Slots {

    private Slots() {}

    /**
     * What to show for the value as it is written, trimmed: the label of the slot's expression ({@code base * 2},
     * {@code Pictures.OK}), {@code ""} when it has none or the host reads none. Never {@code null}.
     *
     * <p>It read {@code ValueContext.source()}, the slot's Java, until 2026-12-14: an unreadable part is a kept
     * expression with a label now, and no Java text reaches a plugin.
     */
    public static String raw(ValueContext ctx) {
        if (ctx == null) return "";
        try {
            return ctx.expression(Object.class).label().map(String::trim).orElse("");
        } catch (RuntimeException unread) {
            // A host that reads no expression, or a slot holding none: nothing to show.
            return "";
        }
    }

    /** Whether there is nothing there yet — a slot never filled in, or a value never set. */
    public static boolean isEmpty(ValueContext ctx) {
        return raw(ctx).isBlank();
    }

    /**
     * What a pill says when the value could not be read: the expression as written, or {@code prompt} when the
     * slot holds nothing at all.
     *
     * <p>The second half of every pill label, after the value's own spelling: {@code ctx.value(T.class)
     * .map(…).orElseGet(() -> Slots.sourceOr(ctx, "Choose…"))}. Both plugins wrote it by hand, ten times,
     * half of them testing {@code raw(ctx).isBlank()} and half {@link #isEmpty} (2026-09-28).
     */
    public static String sourceOr(ValueContext ctx, String prompt) {
        return isEmpty(ctx) ? prompt : raw(ctx);
    }

    // arguments(String) stood here until 2026-09-23, "for SlotContext.enclosingCall() and nothing else". The
    // enclosing call left the contract that day, and with it the last Java this module split.
}
