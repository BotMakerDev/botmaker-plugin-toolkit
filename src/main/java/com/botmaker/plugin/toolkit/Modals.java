// SPDX-FileCopyrightText: 2026 LiQiyeDev
// SPDX-License-Identifier: PolyForm-Noncommercial-1.0.0

package com.botmaker.plugin.toolkit;

import com.botmaker.plugin.api.Dialogs;
import com.botmaker.plugin.api.StudioServices;
import com.botmaker.plugin.api.slot.ValueContext;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.function.Consumer;
import java.util.function.Supplier;

/**
 * The windows a plugin opens, themed and owned correctly without the plugin knowing how either is done.
 *
 * <p>A plugin <b>must not</b> build its own {@link Stage} and show it. Two things go wrong when it does, and
 * neither is visible to the author who did it: the window gets none of the host's stylesheet, so it is a
 * slab of default JavaFX in the middle of a dark application; and with no owner it is a top-level window, so
 * it falls behind the editor instead of over it and does not close with the project. Both are handled here,
 * through {@link com.botmaker.plugin.api.Theme} and {@link com.botmaker.plugin.api.Dialogs#owner()}, which is
 * the whole reason those two are on the contract.
 *
 * <p><b>Cancelling calls nothing.</b> Every callback here is invoked only on a real choice — the same rule
 * {@link com.botmaker.plugin.api.Capture} states, and for the same reason: an editor that writes a default
 * when the user backs out has just destroyed a value nobody asked it to touch.
 */
public final class Modals {

    private Modals() {}

    /**
     * The window a plugin's own window should belong to — the editor's — or {@code null} when there is none
     * (a headless host, or no services at all). {@code Stage.initOwner(null)} is legal, so the answer can be
     * passed straight on.
     */
    public static javafx.stage.Window owner(StudioServices services) {
        return services == null ? null : services.dialogs().ownerWindow().orElse(null);
    }

    /**
     * Any body at all, in a themed and owned window with <i>OK</i> and <i>Cancel</i> under it.
     *
     * <p>The general case of the two below, and the reason it is public: an editor whose modal is a slider, a
     * grid with a search box, or four fields plus a checkbox has nowhere else to go, and the alternative is
     * the plugin building its own {@link Stage} — which is precisely what this class exists to stop. So the
     * shape is offered rather than the widget: the caller owns the body, the toolkit owns the window.
     *
     * <p>{@code onCommit} runs on <i>OK</i> and never on cancel; passing {@code null} gives a window with a
     * single <i>Close</i>, for a body that has already written whatever it was going to write. The
     * {@link Stage} is returned so a body that finishes on its own — a grid where clicking a picture is the
     * answer — can close it.
     */
    public static Stage form(ValueContext ctx, String title, Parent body, Runnable onCommit) {
        return form(ctx == null ? null : ctx.services(), title, body, onCommit);
    }

    /**
     * {@link #form(ValueContext, String, Parent, Runnable)} for a window with no value behind it — a checklist
     * row or a toolbar feature that sets something of its own. The window is themed and owned the same way.
     */
    public static Stage form(StudioServices services, String title, Parent body, Runnable onCommit) {
        Stage stage = new Stage();
        Runnable commit = onCommit == null ? null : () -> {
            stage.close();
            onCommit.run();
        };
        VBox root = Styles.on(new VBox(10, Styles.on(new Label(title), Styles.DIALOG_HEADING), body,
                buttons(commit, stage::close)), Styles.DIALOG_COMPACT);
        show(services, stage, title, root);
        return stage;
    }

    /**
     * What a {@link #window} is, apart from its body: its title, the size it first opens at, the smallest it
     * may be dragged down to ({@code 0} leaves that to the content), and what it blocks while open.
     *
     * @param modality {@link Modality#APPLICATION_MODAL} for a window that must be answered before anything
     *                 else is touched, {@link Modality#NONE} for one that sits beside the editor
     */
    public record Frame(String title, double width, double height, double minWidth, double minHeight,
                        Modality modality) {

        /** A window that blocks the application until it closes. */
        public static Frame modal(String title, double width, double height, double minWidth, double minHeight) {
            return new Frame(title, width, height, minWidth, minHeight, Modality.APPLICATION_MODAL);
        }

        /** A window that stays open beside the editor. */
        public static Frame modeless(String title, double width, double height, double minWidth,
                                     double minHeight) {
            return new Frame(title, width, height, minWidth, minHeight, Modality.NONE);
        }
    }

    /**
     * A plugin's own whole window — a manager, a canvas, a checklist — themed, owned by the editor, and opening
     * at the size the user last left a window of this title at in this session.
     *
     * <p>{@link #form} is for a body with one answer; this is for a body with its own buttons, which is why
     * there is no OK here. The {@link Stage} comes back <b>not yet shown</b>: the caller adds its close
     * handlers and chooses {@code show()} or {@code showAndWait()}.
     */
    public static Stage window(StudioServices services, Frame frame, Parent body) {
        return window(services, owner(services), frame, body);
    }

    /**
     * {@link #window(StudioServices, Frame, Parent)} owned by another of the plugin's windows rather than the
     * editor — a picker opened from a manager belongs to the manager, so it stays above it and closes with it.
     */
    public static Stage window(StudioServices services, javafx.stage.Window owner, Frame frame, Parent body) {
        return window(services, owner, frame, body, null);
    }

    /**
     * {@link #window(StudioServices, javafx.stage.Window, Frame, Parent)} that comes back after the host rebinds the
     * plugin (a dev Reload, a rebuilt jar, the project's libraries changed): the host closes every toolkit window then,
     * since its classes are about to go, and asks {@code reopenKey} what this one showed; once the same project is
     * bound again the key reaches the plugin's {@code reopen} holders, which open it again ({@link Dialogs#keep}).
     * Name in the key what the window was on — its view, its selection — as the plugin will read it back.
     *
     * @param reopenKey asked as the window closes for the rebind, on the FX thread; {@code null} closes it for good
     */
    public static Stage window(StudioServices services, javafx.stage.Window owner, Frame frame, Parent body,
                               Supplier<String> reopenKey) {
        Stage stage = new Stage();
        stage.setTitle(frame.title());
        if (owner != null) stage.initOwner(owner);
        stage.initModality(frame.modality());
        double[] size = WindowSizes.opening(frame.title(), frame.width(), frame.height());
        stage.setScene(services == null ? new javafx.scene.Scene(body, size[0], size[1])
                : services.theme().scene(body, size[0], size[1]));
        if (frame.minWidth() > 0) stage.setMinWidth(frame.minWidth());
        if (frame.minHeight() > 0) stage.setMinHeight(frame.minHeight());
        // A handler, not setOnHidden: the caller keeps that for its own cleanup. A maximized window is not a size
        // the user chose — reopened unmaximized at it, its title bar would sit off the screen.
        stage.addEventHandler(javafx.stage.WindowEvent.WINDOW_HIDDEN, e -> {
            if (!stage.isMaximized() && !stage.isFullScreen()) {
                WindowSizes.remember(frame.title(), stage.getScene().getWidth(), stage.getScene().getHeight());
            }
        });
        if (services != null) services.dialogs().keep(stage, reopenKey);
        return stage;
    }

    /**
     * The numbers of a thing on the screen — a point, a size, a rectangle — each a {@link Fields#stepped}
     * field (Shift steps by ten), a drawing of it to scale beside them, and for a rectangle where it ends.
     * Pasting {@code "x, y"} or {@code "x, y, w, h"} into any field fills them all. OK hands {@code onCommit}
     * one value per label; Cancel hands it nothing (feedback 2, 2026-09-27 — this was a row of bare fields,
     * {@code numbers}, deleted with no caller on 2026-09-28). {@link Editors#tuplePill}'s, and package-private.
     *
     * @param shape which drawing: {@link Editors.Pick#POINT} a point on a grid, {@link Editors.Pick#MEASURE} a
     *              box, anything else with four numbers a rectangle in its frame
     */
    static void tuple(ValueContext ctx, String title, String[] labels, int[] initial, Editors.Pick shape,
                      List<com.botmaker.plugin.toolkit.Region> space, Consumer<int[]> onCommit) {
        String[] names = labels == null ? new String[0] : labels;
        int[] values = new int[names.length];
        for (int i = 0; i < values.length; i++) values[i] = initial != null && i < initial.length ? initial[i] : 0;

        javafx.scene.canvas.Canvas preview = new javafx.scene.canvas.Canvas(180, 120);
        Label readout = Styles.on(new Label(), Styles.CAPTION);
        TextField[] fields = new TextField[names.length];
        Runnable redraw = () -> {
            drawTuple(preview, shape, space, values);
            readout.setText(TupleFields.readout(values));
        };

        javafx.scene.layout.GridPane grid = new javafx.scene.layout.GridPane();
        grid.setHgap(6);
        grid.setVgap(6);
        for (int i = 0; i < names.length; i++) {
            int at = i;
            TextField field = Styles.on(new TextField(Integer.toString(values[i])), Styles.INSET_FIELD);
            field.setPrefColumnCount(6);
            fields[i] = field;
            field.textProperty().addListener((o, was, is) -> {
                java.util.Optional<int[]> pasted = TupleFields.paste(is, values.length);
                if (pasted.isPresent()) {
                    // After this change settles: a field's text cannot be replaced from inside its own listener.
                    javafx.application.Platform.runLater(() -> {
                        for (int k = 0; k < values.length; k++) {
                            values[k] = pasted.get()[k];
                            fields[k].setText(Integer.toString(values[k]));
                        }
                        redraw.run();
                    });
                    return;
                }
                values[at] = parseInt(is);
                redraw.run();
            });
            grid.add(Styles.on(new Label(names[i]), Styles.CAPTION), 0, i);
            grid.add(Fields.stepped(field, (direction, shift) ->
                    field.setText(Integer.toString(TupleFields.step(values[at], direction, shift)))), 1, i);
        }
        Label hint = Styles.on(new Label("Arrows or the wheel step by 1, with Shift by 10. Paste \"x, y\" to "
                + "fill every field."), Styles.DIALOG_HINT);
        hint.setWrapText(true);
        hint.setMaxWidth(420);
        VBox side = new VBox(4, preview, readout);
        HBox body = new HBox(16, grid, side);
        redraw.run();

        Stage stage = new Stage();
        Runnable commit = () -> {
            stage.close();
            if (onCommit != null) onCommit.accept(values.clone());
        };
        VBox root = Styles.on(new VBox(10, Styles.on(new Label(title), Styles.DIALOG_HEADING), body, hint,
                buttons(commit, stage::close)), Styles.DIALOG_COMPACT);
        show(ctx == null ? null : ctx.services(), stage, title, root);
    }

    /**
     * The tuple to scale: a point on a grid, a size as a box, a rectangle inside a frame reaching as far as it
     * does. Drawn in fixed hues that read on both themes, since a canvas is not styled by a stylesheet.
     */
    private static void drawTuple(javafx.scene.canvas.Canvas canvas, Editors.Pick shape,
                                  List<com.botmaker.plugin.toolkit.Region> space, int[] v) {
        javafx.scene.canvas.GraphicsContext g = canvas.getGraphicsContext2D();
        double w = canvas.getWidth();
        double h = canvas.getHeight();
        g.clearRect(0, 0, w, h);
        javafx.scene.paint.Color frame = javafx.scene.paint.Color.gray(0.5, 0.6);
        javafx.scene.paint.Color accent = javafx.scene.paint.Color.web("#3b82f6");
        java.util.Optional<TupleFields.Fit> fitted = shape == Editors.Pick.MEASURE ? java.util.Optional.empty()
                : TupleFields.fit(space, w, h);
        if (fitted.isPresent()) {
            // The space itself, part by part, and the value where it is on it.
            TupleFields.Fit fit = fitted.get();
            g.setStroke(frame);
            g.setLineWidth(1);
            for (com.botmaker.plugin.toolkit.Region part : space) {
                g.strokeRect(fit.x(part.x()) + 0.5, fit.y(part.y()) + 0.5,
                        part.width() * fit.scale() - 1, part.height() * fit.scale() - 1);
            }
            g.setStroke(accent);
            g.setLineWidth(2);
            if (v.length == 2) {
                double x = fit.x(v[0]), y = fit.y(v[1]);
                g.strokeLine(x - 8, y, x + 8, y);
                g.strokeLine(x, y - 8, x, y + 8);
                g.strokeOval(x - 4, y - 4, 8, 8);
            } else if (v.length == 4) {
                double bw = Math.max(1, v[2] * fit.scale()), bh = Math.max(1, v[3] * fit.scale());
                g.setFill(accent.deriveColor(0, 1, 1, 0.25));
                g.fillRect(fit.x(v[0]), fit.y(v[1]), bw, bh);
                g.strokeRect(fit.x(v[0]), fit.y(v[1]), bw, bh);
            }
            return;
        }
        g.setStroke(frame);
        g.setLineWidth(1);
        g.strokeRect(0.5, 0.5, w - 1, h - 1);
        if (v.length == 2 && shape == Editors.Pick.POINT) {
            double span = Math.max(Math.max(Math.abs(v[0]), Math.abs(v[1])) * 1.25, 10);
            double x = Math.max(0, v[0]) / span * w;
            double y = Math.max(0, v[1]) / span * h;
            g.setStroke(javafx.scene.paint.Color.gray(0.5, 0.25));
            for (int i = 1; i < 4; i++) {
                g.strokeLine(w * i / 4, 0, w * i / 4, h);
                g.strokeLine(0, h * i / 4, w, h * i / 4);
            }
            g.setStroke(accent);
            g.setLineWidth(2);
            g.strokeLine(x - 8, y, x + 8, y);
            g.strokeLine(x, y - 8, x, y + 8);
            g.strokeOval(x - 4, y - 4, 8, 8);
        } else if (v.length == 2) {
            double scale = Math.min((w - 20) / Math.max(1, Math.abs(v[0])), (h - 20) / Math.max(1, Math.abs(v[1])));
            double bw = Math.abs(v[0]) * scale;
            double bh = Math.abs(v[1]) * scale;
            g.setFill(accent.deriveColor(0, 1, 1, 0.25));
            g.fillRect((w - bw) / 2, (h - bh) / 2, bw, bh);
            g.setStroke(accent);
            g.setLineWidth(2);
            g.strokeRect((w - bw) / 2, (h - bh) / 2, bw, bh);
        } else if (v.length == 4) {
            double span = Math.max(Math.max(v[0] + v[2], v[1] + v[3]) * 1.1, 10);
            double scale = Math.min(w / span, h / span);
            g.setFill(accent.deriveColor(0, 1, 1, 0.25));
            g.fillRect(v[0] * scale, v[1] * scale, Math.max(1, v[2] * scale), Math.max(1, v[3] * scale));
            g.setStroke(accent);
            g.setLineWidth(2);
            g.strokeRect(v[0] * scale, v[1] * scale, Math.max(1, v[2] * scale), Math.max(1, v[3] * scale));
        }
    }

    /**
     * How a {@link #gallery} is presented — everything about it except what is in it.
     *
     * <p>A record because these five travel together and four of them are strings: a call site passing them
     * positionally would be five unlabelled arguments, three of which are sentences shown to a person.
     *
     * @param title        the window's title and its heading
     * @param coverWidth   the frame each picture is fitted into, in pixels — pictures keep their own ratio
     *                     inside it and are centred, so a landscape image in a portrait frame is letterboxed
     *                     rather than squashed. Library art is portrait (120×160); captured pictures are
     *                     usually square-ish (96×96)
     * @param coverHeight  the other half of that frame
     * @param emptyMessage shown instead of the grid when there is nothing — a normal state (nothing installed,
     *                     no pictures captured yet), which reads as a broken window if left blank
     * @param manualPrompt the prompt of a "…or type it yourself" row under the grid, or {@code null} for no
     *                     such row. What is typed arrives as a {@link Thumbnail} whose value and label are
     *                     both that text
     */
    public record Gallery(String title, double coverWidth, double coverHeight,
                          String emptyMessage, String manualPrompt) {

        /** A gallery of library cover art — portrait frames, a search box, and a manual-id row. */
        public static Gallery covers(String title, String emptyMessage, String manualPrompt) {
            return new Gallery(title, 120, 160, emptyMessage, manualPrompt);
        }
    }

    /**
     * A searchable grid of pictures that is <b>scanned in the background</b>, with an optional row for typing
     * an answer the grid does not contain.
     *
     * <p>The three things it has that a plain grid does not are the three every real library browser in this
     * application needed, each of which is a trap an editor author hits exactly once (the plain grid,
     * {@code chooser}, had no caller and was deleted on 2026-09-28):
     *
     * <ul>
     *   <li><b>{@code items} is called off the JavaFX thread.</b> Listing an installed library or a folder of
     *       captured pictures walks the filesystem; doing that in {@code create} freezes the editor mid-draw,
     *       and the freeze is proportional to how much the user owns, so it never shows up while testing.</li>
     *   <li><b>A search box.</b> A grid is a fine way to choose among twenty things and a bad one among two
     *       hundred, which is an ordinary size for a library somebody has been adding to for years.</li>
     *   <li><b>A manual row.</b> The right answer is often not installed on the machine the bot is being
     *       written on. Without somewhere to type it, the editor is a worse way to say what the plain text
     *       field it replaced could already say.</li>
     * </ul>
     *
     * <p>{@code onChosen} runs on the JavaFX thread, on a real choice only — never on cancel, and never on an
     * empty manual row.
     */
    public static void gallery(ValueContext ctx, Gallery spec, Supplier<List<Thumbnail>> items,
                               Consumer<Thumbnail> onChosen) {
        gallery(ctx == null ? null : ctx.services(), spec, items, onChosen);
    }

    /**
     * {@link #gallery(ValueContext, Gallery, Supplier, Consumer)} for a choice with no value behind it — a
     * checklist row that sets something of its own. The window is themed and owned the same way.
     */
    public static void gallery(StudioServices services, Gallery spec, Supplier<List<Thumbnail>> items,
                               Consumer<Thumbnail> onChosen) {
        double wrap = 4 * (spec.coverWidth() + 12) + 12;

        FlowPane grid = new FlowPane(12, 12);
        grid.setPrefWrapLength(wrap);

        Label status = Styles.on(new Label("Loading…"), Styles.DIALOG_HINT);
        ScrollPane scroll = new ScrollPane(status);
        scroll.setFitToWidth(true);
        scroll.setPrefViewportHeight(Math.max(240, 2.6 * spec.coverHeight()));

        List<Node> tiles = new ArrayList<>();
        List<Thumbnail> loaded = new ArrayList<>();
        TextField search = new TextField();
        search.setPromptText("Search…");
        search.textProperty().addListener((obs, was, query) -> filter(tiles, loaded, query));

        VBox body = new VBox(8, search, scroll);
        body.setPrefWidth(wrap + 36);

        Stage stage = form(services, spec.title(), body, null);
        Consumer<Thumbnail> pick = chosen -> {
            stage.close();
            if (onChosen != null) onChosen.accept(chosen);
        };

        if (spec.manualPrompt() != null) {
            TextField manual = new TextField();
            manual.setPromptText(spec.manualPrompt());
            HBox.setHgrow(manual, javafx.scene.layout.Priority.ALWAYS);
            Button use = new Button("Use");
            Runnable apply = () -> {
                String typed = manual.getText() == null ? "" : manual.getText().trim();
                if (!typed.isEmpty()) pick.accept(Thumbnail.of(typed, typed));
            };
            use.setOnAction(e -> apply.run());
            manual.setOnAction(e -> apply.run());
            HBox row = new HBox(8, manual, use);
            row.setAlignment(Pos.CENTER_LEFT);
            body.getChildren().add(row);
        }

        Async.load("toolkit-gallery-scan", () -> {
            List<Thumbnail> found = items == null ? List.of() : items.get();
            return found == null ? List.<Thumbnail>of() : found;
        }, safe -> {
            if (safe.isEmpty()) {
                status.setText(Values.labelOr(spec.emptyMessage(), "Nothing to choose from yet."));
                return;
            }
            for (Thumbnail item : safe) {
                Node node = cover(item, spec, () -> pick.accept(item));
                loaded.add(item);
                tiles.add(node);
                grid.getChildren().add(node);
            }
            scroll.setContent(grid);
        }, status::setText);
    }

    /** Hides what does not match rather than rebuilding the grid — the pictures are already decoded. */
    private static void filter(List<Node> tiles, List<Thumbnail> items, String query) {
        String needle = query == null ? "" : query.trim().toLowerCase(Locale.ROOT);
        for (int i = 0; i < tiles.size() && i < items.size(); i++) {
            boolean match = needle.isEmpty()
                            || items.get(i).label().toLowerCase(Locale.ROOT).contains(needle);
            tiles.get(i).setVisible(match);
            tiles.get(i).setManaged(match);
        }
    }

    /**
     * One cell of a {@link #gallery}: a picture in a fixed frame, its caption under it.
     *
     * <p>A picture with no image is its initials rather than an empty box — a cover that never downloaded is
     * an ordinary state, and initials still tell two of them apart at a glance.
     */
    private static Node cover(Thumbnail item, Gallery spec, Runnable onPicked) {
        StackPane frame = new StackPane();
        frame.setPrefSize(spec.coverWidth(), spec.coverHeight());
        frame.setMinSize(spec.coverWidth(), spec.coverHeight());
        frame.setMaxSize(spec.coverWidth(), spec.coverHeight());
        if (item.image() != null) {
            ImageView view = new ImageView(item.image());
            view.setPreserveRatio(true);
            view.setFitWidth(spec.coverWidth());
            view.setFitHeight(spec.coverHeight());
            frame.getChildren().add(view);
        } else {
            frame.getChildren().add(Styles.on(new Label(initials(item.label())), Styles.CAPTION_STRONG));
        }

        Label caption = Styles.on(new Label(item.label()), Styles.TILE_NAME);
        caption.setWrapText(true);
        caption.setMaxWidth(spec.coverWidth() + 12);
        caption.setAlignment(Pos.CENTER);

        VBox content = new VBox(6, frame, caption);
        content.setAlignment(Pos.TOP_CENTER);

        Button tile = Styles.on(new Button(), Styles.TILE);
        tile.setGraphic(content);
        tile.setPrefWidth(spec.coverWidth() + 12);
        tile.setOnAction(e -> onPicked.run());
        return tile;
    }

    /** Up to three initials — enough to tell two entries apart, short enough to stay on one line. */
    private static String initials(String label) {
        if (label == null || label.isBlank()) return "?";
        StringBuilder out = new StringBuilder();
        for (String word : label.trim().split("\\s+")) {
            if (!word.isEmpty()) out.append(Character.toUpperCase(word.charAt(0)));
            if (out.length() >= 3) break;
        }
        return out.toString();
    }

    /**
     * The native "choose a program" dialog, run <b>off</b> the JavaFX thread, falling back to JavaFX's own
     * file chooser where there is no native one.
     *
     * <p>Both halves are why this is here rather than left to each editor. A native dialog <em>blocks the
     * calling thread</em> until the user answers it, so opening one on the FX thread freezes the whole
     * application behind a window the user cannot see is theirs to answer — and it happens to work on the
     * platform where the native tool is missing, which is the worst way for a bug like that to be
     * distributed. {@link com.botmaker.plugin.api.Dialogs.Choice#nativeDialogShown()} is the fallback signal,
     * and answering it is a decision no editor should have to make twice.
     *
     * <p>{@code onChosen} runs on the JavaFX thread with a real path, and not at all if the user cancels.
     * {@link Editors#program}'s, and package-private since 2026-09-28: no plugin called it directly.
     */
    static void program(ValueContext ctx, Path initialDir, Consumer<Path> onChosen) {
        if (ctx == null || onChosen == null) return;
        Dialogs dialogs = ctx.services().dialogs();
        Async.load("toolkit-program-chooser", () -> dialogs.chooseProgram(initialDir), choice -> {
            if (choice.nativeDialogShown()) {
                choice.path().ifPresent(onChosen);
            } else {
                dialogs.chooseFile("Choose a program to launch", initialDir).path().ifPresent(onChosen);
            }
        });
    }

    /** <i>Cancel</i> on the left of <i>OK</i>, right-aligned; {@code onOk} null means there is no OK. */
    private static HBox buttons(Runnable onOk, Runnable onCancel) {
        Region spacer = new Region();
        HBox.setHgrow(spacer, javafx.scene.layout.Priority.ALWAYS);
        HBox bar = new HBox(8, spacer);
        Button cancel = new Button(onOk == null ? "Close" : "Cancel");
        cancel.setOnAction(e -> onCancel.run());
        bar.getChildren().add(cancel);
        if (onOk != null) {
            Button ok = Styles.on(new Button("OK"), Styles.PRIMARY_BUTTON);
            ok.setDefaultButton(true);
            ok.setOnAction(e -> onOk.run());
            bar.getChildren().add(ok);
        }
        bar.setAlignment(Pos.CENTER_RIGHT);
        return bar;
    }

    /** Themed, owned by the editor's window, modal to it, and shown without blocking the caller. */
    private static void show(StudioServices services, Stage stage, String title, Parent root) {
        stage.setTitle(title);
        stage.setScene(services == null ? new javafx.scene.Scene(root) : services.theme().scene(root));
        if (services != null) {
            javafx.stage.Window owner = owner(services);
            if (owner != null) {
                stage.initOwner(owner);
                stage.initModality(Modality.WINDOW_MODAL);
            }
            services.theme().apply(stage);
            services.dialogs().keep(stage, null);       // closed by a rebind, before its classes go
        }
        stage.show();
    }

    /** Whatever was typed as a whole number, or {@code 0} — see {@link Values} on why nothing throws here. */
    private static int parseInt(String text) {
        try {
            return Integer.parseInt(text == null ? "" : text.trim());
        } catch (NumberFormatException e) {
            return 0;
        }
    }
}
