package com.example.pd5;

import android.util.Log;

public class Note {

    private static final String TAG = "Note";

    private final String name;
    private final String content;

    public Note(String name, String content) {
        Log.d(TAG, "Note constructor called");
        this.name = name;
        this.content = content;
    }

    public String getName() {
        Log.d(TAG, "getName called");
        return name;
    }

    public String getContent() {
        Log.d(TAG, "getContent called");
        return content;
    }
}