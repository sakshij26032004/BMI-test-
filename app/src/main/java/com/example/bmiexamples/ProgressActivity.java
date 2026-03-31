package com.example.bmiexamples;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import java.util.ArrayList;

public class ProgressActivity extends AppCompatActivity {

    private LineChart lineChart;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_progress);

        lineChart = findViewById(R.id.lineChart);

        String userKey = getIntent().getStringExtra("USER_KEY");
        SharedPreferences sp = getSharedPreferences("BMI_PREFS", Context.MODE_PRIVATE);
        String data = sp.getString(userKey, "");

        ArrayList<Entry> entries = new ArrayList<>();
        if(!data.isEmpty()){
            String[] records = data.split(";;;");
            int index = 0;
            for(String rec : records){
                String[] parts = rec.split(",");
                if(parts.length >= 4){
                    float bmi = Float.parseFloat(parts[3]);
                    entries.add(new Entry(index++, bmi));
                }
            }
        }

        LineDataSet dataSet = new LineDataSet(entries, userKey + "'s BMI Progress");
        LineData lineData = new LineData(dataSet);
        lineChart.setData(lineData);
        lineChart.invalidate();
    }
}