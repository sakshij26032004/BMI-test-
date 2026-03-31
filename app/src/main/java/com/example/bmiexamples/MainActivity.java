package com.example.bmiexamples;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import java.text.SimpleDateFormat;
import java.util.Date;

public class MainActivity extends AppCompatActivity {

    EditText edtUserName, edtWeight, edtHeightFt, edtHeightIn;
    Button btnCalculate, btnShare, btnViewHistory, btnProgress;
    TextView txtResult;
    LinearLayout llmain;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtUserName = findViewById(R.id.edtUserName);
        edtWeight = findViewById(R.id.edtWeight);
        edtHeightFt = findViewById(R.id.edtHeightFt);
        edtHeightIn = findViewById(R.id.edtHeightIn);

        btnCalculate = findViewById(R.id.btnCalculate);
        btnShare = findViewById(R.id.btnShare);
        btnViewHistory = findViewById(R.id.btnViewHistory);
        btnProgress = findViewById(R.id.btnProgress);

        txtResult = findViewById(R.id.txtResult);
        llmain = findViewById(R.id.llMain);

        btnCalculate.setOnClickListener(v -> {
            String userName = edtUserName.getText().toString().trim();
            if(userName.isEmpty()){
                Toast.makeText(this, "Enter Username", Toast.LENGTH_SHORT).show();
                return;
            }

            if(edtWeight.getText().toString().isEmpty() ||
                    edtHeightFt.getText().toString().isEmpty() ||
                    edtHeightIn.getText().toString().isEmpty()){
                Toast.makeText(this, "Please enter all values", Toast.LENGTH_SHORT).show();
                return;
            }

            int wt = Integer.parseInt(edtWeight.getText().toString());
            int ft = Integer.parseInt(edtHeightFt.getText().toString());
            int in = Integer.parseInt(edtHeightIn.getText().toString());

            int totalIn = ft*12 + in;
            double totalCm = totalIn*2.53;
            double totalM = totalCm/100;
            double bmi = wt / (totalM*totalM);

            String category;
            if(bmi > 25){
                category = "OverWeight";
                txtResult.setText("You're OverWeight");
                llmain.setBackgroundColor(getResources().getColor(R.color.colorOw));
            } else if(bmi < 18){
                category = "UnderWeight";
                txtResult.setText("You're UnderWeight");
                llmain.setBackgroundColor(getResources().getColor(R.color.colorUw));
            } else {
                category = "Healthy";
                txtResult.setText("You're Healthy");
                llmain.setBackgroundColor(getResources().getColor(R.color.colorH));
            }

            // Save data per user
            String date = new SimpleDateFormat("dd-MM-yy").format(new Date());
            String record = date + "," + wt + "," + ft + "'" + in + "\"" + "," + String.format("%.2f", bmi) + "," + category;

            SharedPreferences sp = getSharedPreferences("BMI_PREFS", Context.MODE_PRIVATE);
            String existingHistory = sp.getString(userName, "");
            existingHistory += record + ";;;";
            sp.edit().putString(userName, existingHistory).apply();
        });

        btnShare.setOnClickListener(v -> {
            String resultText = txtResult.getText().toString();
            if(resultText.isEmpty() || resultText.equals("Result")){
                Toast.makeText(this, "Please calculate BMI first", Toast.LENGTH_SHORT).show();
                return;
            }
            String date = new SimpleDateFormat("dd-MM-yy").format(new Date());
            String shareMessage = "BMI Result on " + date + ": " + resultText;
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT, shareMessage);
            startActivity(Intent.createChooser(shareIntent, "Share via"));
        });

        btnViewHistory.setOnClickListener(v -> {
            String userName = edtUserName.getText().toString().trim();
            if(userName.isEmpty()){
                Toast.makeText(this, "Enter Username", Toast.LENGTH_SHORT).show();
                return;
            }
            Intent intent = new Intent(MainActivity.this, HistoryActivity.class);
            intent.putExtra("USER_KEY", userName);
            startActivity(intent);
        });

        btnProgress.setOnClickListener(v -> {
            String userName = edtUserName.getText().toString().trim();
            if(userName.isEmpty()){
                Toast.makeText(this, "Enter Username", Toast.LENGTH_SHORT).show();
                return;
            }
            Intent intent = new Intent(MainActivity.this, ProgressActivity.class);
            intent.putExtra("USER_KEY", userName);
            startActivity(intent);
        });
    }
}