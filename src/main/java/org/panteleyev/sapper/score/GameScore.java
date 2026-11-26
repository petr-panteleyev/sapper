// Copyright (c) Petr Panteleyev
// SPDX-License-Identifier: MIT
package org.panteleyev.sapper.score;

import org.panteleyev.sapper.game.BoardSize;

import java.time.LocalDate;
import java.time.LocalTime;

public record GameScore(BoardSize boardSize, LocalDate date, LocalTime time) {
}
