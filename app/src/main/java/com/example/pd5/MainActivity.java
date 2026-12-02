package com.example.pd5;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.ListView;
import android.widget.SimpleAdapter;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "MainActivity";
    private static final String KEY_NAME = "name";
    private static final String KEY_CONTENT = "content";

    private ListView lvNotes;
    private TextView txtEmpty;
    private NoteStorage noteStorage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.d(TAG, "onCreate called");
        setContentView(R.layout.activity_main);

        lvNotes = findViewById(R.id.lvNotes);
        txtEmpty = findViewById(R.id.txtEmpty);
        noteStorage = new NoteStorage(this);
        lvNotes.setEmptyView(txtEmpty);
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG, "onResume called");
        refreshNotes();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        Log.d(TAG, "onCreateOptionsMenu called");
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        Log.d(TAG, "onOptionsItemSelected called");
        int itemId = item.getItemId();
        if (itemId == R.id.menuAddNote) {
            startActivity(new Intent(this, AddNoteActivity.class));
            return true;
        } else if (itemId == R.id.menuDeleteNote) {
            startActivity(new Intent(this, DeleteNoteActivity.class));
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void refreshNotes() {
        Log.d(TAG, "refreshNotes called");
        List<Map<String, String>> data = new ArrayList<>();
        for (Note note : noteStorage.loadNotes()) {
            Map<String, String> row = new HashMap<>();
            row.put(KEY_NAME, note.getName());
            row.put(KEY_CONTENT, note.getContent());
            data.add(row);
        }

        SimpleAdapter adapter = new SimpleAdapter(
                this,
                data,
                android.R.layout.simple_list_item_2,
                new String[]{KEY_NAME, KEY_CONTENT},
                new int[]{android.R.id.text1, android.R.id.text2});
        lvNotes.setAdapter(adapter);
    }
}