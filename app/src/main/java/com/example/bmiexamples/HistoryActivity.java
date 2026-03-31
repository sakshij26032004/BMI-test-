package com.example.bmiexamples;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class HistoryActivity extends AppCompatActivity {

    private List<String> records;
    private HistoryAdapter adapter;
    private ListView lvHistory;
    private String userName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history);

        lvHistory = findViewById(R.id.lvHistory);

        // Username from MainActivity
        userName = getIntent().getStringExtra("USER_KEY");

        // Load records from SharedPreferences
        records = getRecordsFromSharedPreferences(userName);

        adapter = new HistoryAdapter(this, records, position -> {
            // Delete record
            records.remove(position);
            saveRecordsToSharedPreferences(records, userName);
            adapter.notifyDataSetChanged();
        });

        lvHistory.setAdapter(adapter);
    }

    // Load records for this user
    private List<String> getRecordsFromSharedPreferences(String userName) {
        SharedPreferences sp = getSharedPreferences("BMI_PREFS", Context.MODE_PRIVATE);
        String savedData = sp.getString(userName, "");
        if (savedData.isEmpty()) return new ArrayList<>();
        else return new ArrayList<>(Arrays.asList(savedData.split(";;;")));
    }

    // Save updated records after deletion
    private void saveRecordsToSharedPreferences(List<String> records, String userName) {
        SharedPreferences sp = getSharedPreferences("BMI_PREFS", Context.MODE_PRIVATE);
        StringBuilder sb = new StringBuilder();
        for (String r : records) {
            sb.append(r).append(";;;");
        }
        sp.edit().putString(userName, sb.toString()).apply();
    }
}