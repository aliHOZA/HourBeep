/*
 * Hour Beep
 * Copyright (C) 2026 ali HOSSEINZADEH
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, version 3.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program. If not, see <https://www.gnu.org/licenses/>.
 */

package dev.hourbeep;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;

import java.util.Locale;

final class LocaleHelper {
    private LocaleHelper() {}

    static Context wrap(Context context) {
        String tag = Prefs.language(context);
        if (tag == null || tag.isEmpty()) {
            return context;
        }
        Locale locale = localeFor(tag);
        Locale.setDefault(locale);
        Configuration config = new Configuration(context.getResources().getConfiguration());
        config.setLocale(locale);
        config.setLayoutDirection(locale);
        return context.createConfigurationContext(config);
    }

    static Locale localeFor(String tag) {
        if (Prefs.LANG_FA.equals(tag)) {
            return new Locale("fa");
        }
        return Locale.ENGLISH;
    }

    static void applyLayoutDirection(Context context) {
        String tag = Prefs.language(context);
        if (tag == null || tag.isEmpty()) {
            return;
        }
        Locale locale = localeFor(tag);
        int direction = Prefs.LANG_FA.equals(tag)
                ? android.view.View.LAYOUT_DIRECTION_RTL
                : android.view.View.LAYOUT_DIRECTION_LTR;
        if (context instanceof android.app.Activity) {
            android.view.View root = ((android.app.Activity) context)
                    .getWindow().getDecorView();
            root.setLayoutDirection(direction);
        }
        Resources resources = context.getResources();
        Configuration config = resources.getConfiguration();
        config.setLayoutDirection(locale);
    }
}
