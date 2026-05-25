package com.example.sprint2.util;

import android.content.Context;
import android.content.SharedPreferences;

public class PrefsHelper {
    private static final String PREFS_NAME = "CodersQuestPrefs";
    private static final String KEY_LOGGED_IN = "isLoggedIn";
    private static final String KEY_XP = "user_xp";
    private static final String KEY_LEVEL = "user_level";

    private static SharedPreferences getPrefs(Context context) {
        return context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    }

    public static void setLoggedIn(Context context, boolean loggedIn) {
        getPrefs(context).edit().putBoolean(KEY_LOGGED_IN, loggedIn).apply();
    }

    public static boolean isLoggedIn(Context context) {
        return getPrefs(context).getBoolean(KEY_LOGGED_IN, false);
    }

    public static void addXp(Context context, int amount) {
        SharedPreferences p = getPrefs(context);
        int xp = p.getInt(KEY_XP, 0) + amount;
        int lvl = p.getInt(KEY_LEVEL, 1);
        if (xp >= 100) {
            lvl++;
            xp -= 100;
        }
        p.edit().putInt(KEY_XP, xp).putInt(KEY_LEVEL, lvl).apply();
    }

    public static int getLevel(Context context) { return getPrefs(context).getInt(KEY_LEVEL, 1); }
    public static int getXp(Context context) { return getPrefs(context).getInt(KEY_XP, 0); }
}