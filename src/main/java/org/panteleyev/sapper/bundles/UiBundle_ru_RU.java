// Copyright (c) Petr Panteleyev
// SPDX-License-Identifier: MIT
package org.panteleyev.sapper.bundles;

import org.panteleyev.util.StringBundle;

public class UiBundle_ru_RU extends StringBundle {
    @Override
    protected Object[][] getContents() {
        return new Object[][]{
                {I18N.ABOUT.name(), "О программе"},
                {I18N.DATE.name(), "Дата"},
                {I18N.EXIT.name(), "Выход"},
                {I18N.FILE.name(), "Файл"},
                {I18N.GAME.name(), "Игра"},
                {I18N.HEIGHT.name(), "Высота"},
                {I18N.HELP.name(), "Справка"},
                {I18N.MINEFIELD.name(), "Минное поле"},
                {I18N.MINES.name(), "Мины"},
                {I18N.NEW.name(), "Новая"},
                {I18N.RESULTS.name(), "Результаты"},
                {I18N.SAPPER.name(), "Сапёр"},
                {I18N.TIME.name(), "Время"},
                {I18N.WIDTH.name(), "Ширина"},
                {I18N.USER_GAME.name(), "Пользовательская"},
                {I18N.LARGE_GAME.name(), "Большая"},
                {I18N.MEDIUM_GAME.name(), "Средняя"},
                {I18N.SMALL_GAME.name(), "Маленькая"},
                {I18N.CREATE_DESKTOP_ENTRY.name(), "Создать ярлык приложения"},
        };
    }
}
