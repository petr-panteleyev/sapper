// Copyright (c) Petr Panteleyev
// SPDX-License-Identifier: MIT
package org.panteleyev.sapper;

import org.panteleyev.sapper.bundles.I18N;
import org.panteleyev.sapper.bundles.UiBundle;
import org.panteleyev.util.StringBundle;

import java.util.ResourceBundle;

import static java.util.ResourceBundle.getBundle;
import static org.panteleyev.util.StringBundle.getStringBundle;

public final class Constants {
    public static final ResourceBundle BUILD_INFO_BUNDLE = getBundle("buildInfo");
    public static final StringBundle UI = getStringBundle(UiBundle.class.getCanonicalName());

    public static final String APP_TITLE = UI.get(I18N.SAPPER);

    private Constants() {
    }
}
