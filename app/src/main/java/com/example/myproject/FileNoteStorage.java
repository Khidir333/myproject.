package com.example.myproject;

import android.content.Context;

import java.io.BufferedReader;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class FileNoteStorage implements NoteStorage {

    private static final String FILE_NAME = "notes.txt";
    private Context context;

    public FileNoteStorage(Context context) {
        this.context = context;
    }

    @Override
    public void saveNote(Note note) {
        try {
            FileOutputStream fos = context.openFileOutput(FILE_NAME, Context.MODE_APPEND);
            String line = note.getTitle() + "|" + note.getContent() + "\n";
            fos.write(line.getBytes());
            fos.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Note> getNotes() {
        List<Note> notes = new ArrayList<>();

        try {
            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(context.openFileInput(FILE_NAME))
            );

            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length == 2) {
                    notes.add(new Note(parts[0], parts[1]));
                }
            }
            reader.close();
        } catch (IOException ignored) {
        }

        return notes;
    }

    @Override
    public void deleteNote(String title) {
        List<Note> notes = getNotes();

        try {
            FileOutputStream fos = context.openFileOutput(FILE_NAME, Context.MODE_PRIVATE);

            for (Note note : notes) {
                if (!note.getTitle().equals(title)) {
                    String line = note.getTitle() + "|" + note.getContent() + "\n";
                    fos.write(line.getBytes());
                }
            }
            fos.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
