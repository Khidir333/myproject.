package com.example.myproject;

import java.util.List;

public interface NoteStorage {

    void saveNote(Note note);

    List<Note> getNotes();

    void deleteNote(String title);
}
