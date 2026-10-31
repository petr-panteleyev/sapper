// Copyright © 2024-2026 Petr Panteleyev
// SPDX-License-Identifier: BSD-2-Clause
package org.panteleyev.sapper;

import javafx.beans.property.ReadOnlyStringProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

import java.time.Duration;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.atomic.AtomicReference;

import static javafx.application.Platform.runLater;

public final class GameTimer {
    private final class GameTimerTask extends TimerTask {
        @Override
        public void run() {
            var time = localTime.updateAndGet(t -> t.plusSeconds(1));
            runLater(() -> timeStringProperty.set(FORMATTER.format(time)));
        }
    }

    private static final Duration FIXED_RATE = Duration.ofSeconds(1);
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("mm:ss");
    private static final String INITIAL_DISPLAY = "00:00";

    private final Timer timer = new Timer(true);
    private final AtomicReference<LocalTime> localTime = new AtomicReference<>(LocalTime.MIN);
    private TimerTask timerTask = new GameTimerTask();      // initialized to avoid NPE on first start or stop

    private final StringProperty timeStringProperty = new SimpleStringProperty(INITIAL_DISPLAY);

    public ReadOnlyStringProperty timeStringProperty() {
        return timeStringProperty;
    }

    public LocalTime getLocalTime() {
        return localTime.get();
    }

    synchronized
    public void start() {
        stop();
        localTime.set(LocalTime.MIN);
        timerTask = new GameTimerTask();
        timer.scheduleAtFixedRate(timerTask, FIXED_RATE.toMillis(), FIXED_RATE.toMillis());
    }

    synchronized
    public void stop() {
        timerTask.cancel();
    }

    public void reset() {
        runLater(() -> timeStringProperty.set(INITIAL_DISPLAY));
    }
}
