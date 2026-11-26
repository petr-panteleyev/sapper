// Copyright (c) Petr Panteleyev
// SPDX-License-Identifier: MIT
package org.panteleyev.sapper.game;

public enum GameStatus {
    INITIAL(false),
    IN_PROGRESS(false),
    SUCCESS(true),
    FAILURE(true);

    private final boolean isFinal;

    GameStatus(boolean isFinal) {
        this.isFinal = isFinal;
    }

    public boolean isFinal() {
        return isFinal;
    }
}
