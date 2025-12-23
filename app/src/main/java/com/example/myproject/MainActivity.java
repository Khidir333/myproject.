package com.example.myproject;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private ListView listViewNotes;
    private StorageManager storageManager;
    private ArrayAdapter<String> adapter;
    private List<String> noteTitles;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listViewNotes = findViewById(R.id.listViewNotes);
        storageManager = new StorageManager(this);

        noteTitles = new ArrayList<>();
        adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                noteTitles
        );

        listViewNotes.setAdapter(adapter);
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadNotes();
    }

    private void loadNotes() {
        noteTitles.clear();

        NoteStorage storage = storageManager.getStorage();
        for (Note note : storage.getNotes()) {
            noteTitles.add(note.getTitle());
        }

        adapter.notifyDataSetChanged();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        int id = item.getItemId();

        if (id == R.id.menu_add) {
            Toast.makeText(this, "Add Note clicked", Toast.LENGTH_SHORT).show();
            return true;
        }

        if (id == R.id.menu_delete) {
            Toast.makeText(this, "Delete Note clicked", Toast.LENGTH_SHORT).show();
            return true;
        }

        if (id == R.id.menu_switch) {
            storageManager.switchStorage();
            Toast.makeText(this, "Storage switched", Toast.LENGTH_SHORT).show();
            loadNotes();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}
