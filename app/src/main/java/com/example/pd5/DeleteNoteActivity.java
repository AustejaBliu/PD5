package com.example.pd5;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class DeleteNoteActivity extends AppCompatActivity {

    private static final String TAG = "DeleteNoteActivity";

    private Spinner spinnerNotes;
    private Button btnDeleteNote;
    private TextView txtNoNotes;
    private NoteStorage noteStorage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.d(TAG, "onCreate called");
        setContentView(R.layout.activity_delete_note);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        spinnerNotes = findViewById(R.id.spinnerNotes);
        btnDeleteNote = findViewById(R.id.btnDeleteNote);
        txtNoNotes = findViewById(R.id.txtNoNotes);
        noteStorage = new NoteStorage(this);

        btnDeleteNote.setOnClickListener(view -> deleteSelectedNote());
        loadSpinner();
    }

    @Override
    public boolean onSupportNavigateUp() {
        Log.d(TAG, "onSupportNavigateUp called");
        finish();
        return true;
    }

    private void loadSpinner() {
        Log.d(TAG, "loadSpinner called");
        List<String> noteNames = new ArrayList<>();
        for (Note note : noteStorage.loadNotes()) {
            noteNames.add(note.getName());
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_item, noteNames);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerNotes.setAdapter(adapter);

        boolean hasNotes = !noteNames.isEmpty();
        btnDeleteNote.setEnabled(hasNotes);
        spinnerNotes.setEnabled(hasNotes);
        txtNoNotes.setVisibility(hasNotes ? View.GONE : View.VISIBLE);
    }

    private void deleteSelectedNote() {
        Log.d(TAG, "deleteSelectedNote called");
        int position = spinnerNotes.getSelectedItemPosition();
        if (position == AdapterView.INVALID_POSITION) {
            return;
        }

        noteStorage.deleteNote(position);
        Toast.makeText(this, R.string.msg_note_deleted, Toast.LENGTH_SHORT).show();
        loadSpinner();
    }
}