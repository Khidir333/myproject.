package com.example.myproject;

import android.content.Context;
import android.content.SharedPreferences;

public class StorageManager {

    private static final String SETTINGS_PREFS = "storage_settings";
    private static final String KEY_USE_FILE = "use_file_storage";

    private SharedPreferences preferences;
    private Context context;

    public StorageManager(Context context) {
        this.context = context;
        preferences = context.getSharedPreferences(SETTINGS_PREFS, Context.MODE_PRIVATE);
    }

    public NoteStorage getStorage() {
        boolean useFileStorage = preferences.getBoolean(KEY_USE_FILE, false);

        if (useFileStorage) {
            return new FileNoteStorage(context);
        } else {
            return new SharedPreferencesNoteStorage(context);
        }
    }

    public void switchStorage() {
        boolean current = preferences.getBoolean(KEY_USE_FILE, false);
        preferences.edit().putBoolean(KEY_USE_FILE, !current).apply();
    }

    public boolean isUsingFileStorage() {
        return preferences.getBoolean(KEY_USE_FILE, false);
    }
}
