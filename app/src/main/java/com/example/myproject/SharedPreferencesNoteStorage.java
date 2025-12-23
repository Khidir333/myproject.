package com.example.myproject;

import android.content.Context;
import android.content.SharedPreferences;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class SharedPreferencesNoteStorage implements NoteStorage {

    private static final String PREFS_NAME = "notes_storage";
    private SharedPreferences sharedPreferences;

    public SharedPreferencesNoteStorage(Context context) {
        sharedPreferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    }

    @Override
    public void saveNote(Note note) {
        sharedPreferences.edit()
                .putString(note.getTitle(), note.getContent())
                .apply();
    }

    @Override
    public List<Note> getNotes() {
        Map<String, ?> allNotes = sharedPreferences.getAll();
        List<Note> notes = new ArrayList<>();

        for (String key : allNotes.keySet()) {
            notes.add(new Note(key, allNotes.get(key).toString()));
        }

        return notes;
    }

    @Override
    public void deleteNote(String title) {
        sharedPreferences.edit().remove(title).apply();
    }
}
