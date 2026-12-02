package com.example.pd5;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class NoteStorage {

    private static final String TAG = "NoteStorage";
    private static final String PREFS_NAME = "notes_prefs";
    private static final String KEY_NOTES = "notes_json";
    private static final String JSON_NAME = "name";
    private static final String JSON_CONTENT = "content";

    private final SharedPreferences sharedPreferences;

    public NoteStorage(Context context) {
        Log.d(TAG, "NoteStorage constructor called");
        sharedPreferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    }

    public List<Note> loadNotes() {
        Log.d(TAG, "loadNotes called");
        List<Note> notes = new ArrayList<>();
        String json = sharedPreferences.getString(KEY_NOTES, "[]");
        try {
            JSONArray jsonArray = new JSONArray(json);
            for (int i = 0; i < jsonArray.length(); i++) {
                JSONObject jsonObject = jsonArray.getJSONObject(i);
                notes.add(new Note(
                        jsonObject.getString(JSON_NAME),
                        jsonObject.getString(JSON_CONTENT)));
            }
        } catch (JSONException e) {
            Log.e(TAG, "loadNotes failed", e);
        }
        return notes;
    }

    public void addNote(Note note) {
        Log.d(TAG, "addNote called");
        List<Note> notes = loadNotes();
        notes.add(note);
        saveNotes(notes);
    }

    public void deleteNote(int position) {
        Log.d(TAG, "deleteNote called");
        List<Note> notes = loadNotes();
        if (position >= 0 && position < notes.size()) {
            notes.remove(position);
            saveNotes(notes);
        }
    }

    public boolean noteNameExists(String name) {
        Log.d(TAG, "noteNameExists called");
        for (Note note : loadNotes()) {
            if (note.getName().equalsIgnoreCase(name)) {
                return true;
            }
        }
        return false;
    }

    private void saveNotes(List<Note> notes) {
        Log.d(TAG, "saveNotes called");
        try {
            JSONArray jsonArray = new JSONArray();
            for (Note note : notes) {
                JSONObject jsonObject = new JSONObject();
                jsonObject.put(JSON_NAME, note.getName());
                jsonObject.put(JSON_CONTENT, note.getContent());
                jsonArray.put(jsonObject);
            }
            sharedPreferences.edit().putString(KEY_NOTES, jsonArray.toString()).apply();
        } catch (JSONException e) {
            Log.e(TAG, "saveNotes failed", e);
        }
    }
}