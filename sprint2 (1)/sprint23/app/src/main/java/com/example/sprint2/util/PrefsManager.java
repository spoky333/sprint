package com.example.sprint2.util;

import android.content.Context;
import android.content.SharedPreferences;

public class PrefsManager {
    private SharedPreferences p;
    public PrefsManager(Context c) { p = c.getSharedPreferences("AppPrefs", Context.MODE_PRIVATE); }

    public void setLogin(boolean status, String email) {
        p.edit().putBoolean("isLoggedIn", status).putString("email", email).apply();
    }

    public boolean isLoggedIn() { return p.getBoolean("isLoggedIn", false); }
    public void logout() { p.edit().clear().apply(); }
}