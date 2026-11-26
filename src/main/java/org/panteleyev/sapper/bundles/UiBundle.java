// Copyright (c) Petr Panteleyev
// SPDX-License-Identifier: MIT
package org.panteleyev.sapper.bundles;

import org.panteleyev.util.StringBundle;

public class UiBundle extends StringBundle {
    @Override
    protected Object[][] getContents() {
        return new Object[][]{
                {I18N.ABOUT.name(), "About"},
                {I18N.DATE.name(), "Date"},
                {I18N.EXIT.name(), "Exit"},
                {I18N.FILE.name(), "File"},
                {I18N.GAME.name(), "Game"},
                {I18N.HEIGHT.name(), "Height"},
                {I18N.HELP.name(), "Help"},
                {I18N.MINEFIELD.name(), "Minefield"},
                {I18N.MINES.name(), "Mines"},
                {I18N.NEW.name(), "New"},
                {I18N.RESULTS.name(), "Results"},
                {I18N.SAPPER.name(), "Sapper"},
                {I18N.TIME.name(), "Time"},
                {I18N.WIDTH.name(), "Width"},
                {I18N.USER_GAME.name(), "Custom"},
                {I18N.LARGE_GAME.name(), "Large"},
                {I18N.MEDIUM_GAME.name(), "Medium"},
                {I18N.SMALL_GAME.name(), "Small"},
                {I18N.CREATE_DESKTOP_ENTRY.name(), "Create Desktop Entry"},
        };
    }
}
