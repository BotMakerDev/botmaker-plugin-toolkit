// SPDX-FileCopyrightText: 2026 LiQiyeDev
// SPDX-License-Identifier: PolyForm-Noncommercial-1.0.0

package com.botmaker.plugin.toolkit;

import com.botmaker.plugin.api.ask.Answer;
import com.botmaker.plugin.api.ask.AskWindow;
import com.botmaker.plugin.api.ask.Question;
import javafx.application.Platform;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;

/**
 * The question a run asks its user, drawn (2026-12-18, spec {@code 2026-12-12-ask-once-choices-design.md}; layout C,
 * the user's pick): the prompt, then a click on a choice answering a {@link Question.Kind#ONE}, clicks in order
 * numbering an {@link Question.Kind#ORDERED} (a numbered row clicked again leaves, Clear starts over), a field for a
 * plain {@link Question.Kind#VALUE}. A value no line of text answers is answered in Studio or by tool, said so.
 *
 * <p>{@link #pane} is the body alone, for a plugin's own window; {@link #window} is the whole window a run shows,
 * which the contract's {@code RunChannel.ask(card, question, window)} takes.
 */
public final class Asks {

    /** Shown for a value no line of text answers: only a tool answers it, through Studio's assistant. */
    public static final String ELSEWHERE = "Answer it by tool, through Studio's assistant.";

    private Asks() {}

    /**
     * {@code question}'s body: what it answers goes to {@code answered}, once per try, empty for Cancel. Built on the FX
     * thread.
     */
    public static Parent pane(Question question, Consumer<Optional<Answer>> answered) {
        Label prompt = new Label(question.prompt());
        prompt.setWrapText(true);
        prompt.setStyle("-fx-font-weight: bold; -fx-font-size: 1.15em;");
        VBox body = new VBox(8, prompt);
        body.setPadding(new Insets(14));
        body.setMinWidth(300);
        Button cancel = new Button("Cancel");
        cancel.setCancelButton(true);
        cancel.setOnAction(e -> answered.accept(Optional.empty()));
        HBox buttons = new HBox(6);
        buttons.setAlignment(Pos.CENTER_RIGHT);
        switch (question.kind()) {
            case ONE -> {
                body.getChildren().add(hint("Click one."));
                for (int i = 0; i < question.labels().size(); i++) {
                    int position = i;
                    Button row = row(question.labels().get(i));
                    row.setOnAction(e -> answered.accept(Optional.of(Answer.picks(List.of(position)))));
                    body.getChildren().add(row);
                }
                buttons.getChildren().add(cancel);
            }
            case ORDERED -> {
                body.getChildren().add(hint("Click them in the order to try."));
                Ranking ranking = new Ranking(question.labels());
                body.getChildren().addAll(ranking.rows);
                Button clear = new Button("Clear");
                clear.setOnAction(e -> ranking.clear());
                Button ok = ok();
                ok.disableProperty().bind(ranking.empty);
                ok.setOnAction(e -> answered.accept(Optional.of(Answer.picks(ranking.positions()))));
                buttons.getChildren().addAll(clear, cancel, ok);
            }
            case VALUE -> {
                if (question.plain()) {
                    TextField field = new TextField(question.startTyped().orElse(""));
                    Label wrong = hint("");
                    Button ok = ok();
                    ok.setOnAction(e -> {
                        Optional<Answer> typed = question.typed(field.getText());
                        if (typed.isPresent()) {
                            answered.accept(typed);
                        } else {
                            wrong.setText("That is not a value of this question.");
                        }
                    });
                    body.getChildren().addAll(field, wrong);
                    buttons.getChildren().addAll(cancel, ok);
                } else {
                    body.getChildren().add(hint(ELSEWHERE));
                    buttons.getChildren().add(cancel);
                }
            }
            case UNKNOWN -> {
                body.getChildren().add(hint(ELSEWHERE));
                buttons.getChildren().add(cancel);
            }
        }
        body.getChildren().add(buttons);
        return body;
    }

    /**
     * The window a run shows {@code title}'s questions in ({@code title}: who asks, the bot's name): its own stage,
     * on top, started on the FX thread, which starts the JavaFX platform when the run has none yet.
     */
    public static AskWindow window(String title) {
        return new Shown(title);
    }

    private static Label hint(String text) {
        Label hint = new Label(text);
        hint.setWrapText(true);
        hint.setStyle("-fx-opacity: 0.7;");
        return hint;
    }

    private static Button row(String label) {
        Button row = new Button(label);
        row.setMaxWidth(Double.MAX_VALUE);
        row.setAlignment(Pos.CENTER_LEFT);
        return row;
    }

    private static Button ok() {
        Button ok = new Button("OK");
        ok.setDefaultButton(true);
        return ok;
    }

    /** An ordered question's rows, numbered by the order they were clicked. */
    private static final class Ranking {
        private final List<String> labels;
        private final List<Button> rows = new ArrayList<>();
        private final List<Integer> order = new ArrayList<>();
        private final BooleanProperty empty = new SimpleBooleanProperty(true);

        Ranking(List<String> labels) {
            this.labels = labels;
            for (int i = 0; i < labels.size(); i++) {
                int position = i;
                Button row = row(labels.get(i));
                row.setOnAction(e -> toggle(position));
                rows.add(row);
            }
        }

        private void toggle(int position) {
            if (!order.remove(Integer.valueOf(position))) order.add(position);
            redraw();
        }

        void clear() {
            order.clear();
            redraw();
        }

        List<Integer> positions() {
            return List.copyOf(order);
        }

        private void redraw() {
            for (int i = 0; i < rows.size(); i++) {
                int rank = order.indexOf(i);
                rows.get(i).setText(rank < 0 ? labels.get(i) : (rank + 1) + "   " + labels.get(i));
                rows.get(i).setOpacity(rank < 0 && !order.isEmpty() ? 0.6 : 1);
            }
            empty.set(order.isEmpty());
        }
    }

    /**
     * {@link #window}: one stage per question, closed by the host or by its own Cancel; closing it by its title bar
     * cancels the question too, as Cancel does, so the bot never waits on a window nobody sees.
     */
    private static final class Shown implements AskWindow {
        private static final AtomicBoolean STARTED = new AtomicBoolean();
        private final String title;
        private volatile Stage stage;
        private volatile boolean closed;

        Shown(String title) {
            this.title = title == null ? "" : title;
        }

        @Override
        public void show(Question question, Consumer<Optional<Answer>> answered) {
            started();
            Platform.runLater(() -> {
                if (closed) return;
                Stage shown = new Stage();
                shown.setTitle(title.isBlank() ? "The bot asks" : title + " asks");
                shown.setAlwaysOnTop(true);
                Parent body = pane(question, answered);
                VBox.setVgrow(body, Priority.ALWAYS);
                shown.setScene(new Scene(body));
                shown.setOnCloseRequest(e -> answered.accept(Optional.empty()));
                stage = shown;
                shown.show();
                shown.toFront();
            });
        }

        @Override
        public void close() {
            closed = true;
            Platform.runLater(() -> {
                Stage shown = stage;
                if (shown != null) shown.close();
            });
        }

        /**
         * Starts JavaFX in a run that has none yet, kept up between questions; a run that has it already keeps its own
         * settings. JavaFX's threads would keep the run's JVM alive once the bot ended, so a started platform exits as
         * soon as no thread but its own and the JVM's last one is left.
         */
        private static void started() {
            if (!STARTED.compareAndSet(false, true)) return;
            Set<Thread> before = Thread.getAllStackTraces().keySet();
            CountDownLatch up = new CountDownLatch(1);
            try {
                Platform.startup(up::countDown);
            } catch (IllegalStateException running) {
                return;   // the platform runs already: whoever started it ends it
            }
            Platform.setImplicitExit(false);
            Thread watch = new Thread(() -> exitWhenAlone(before, up), "botmaker-ask-window-exit");
            watch.setDaemon(true);
            watch.start();
        }

        private static void exitWhenAlone(Set<Thread> before, CountDownLatch up) {
            try {
                up.await();
                Set<Thread> platform = new HashSet<>(Thread.getAllStackTraces().keySet());
                platform.removeAll(before);
                while (true) {
                    Thread.sleep(500);
                    boolean alone = Thread.getAllStackTraces().keySet().stream()
                            .filter(thread -> thread.isAlive() && !thread.isDaemon())
                            .allMatch(thread -> platform.contains(thread) || thread.getName().equals("DestroyJavaVM"));
                    if (alone) {
                        Platform.exit();
                        return;
                    }
                }
            } catch (InterruptedException stop) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
