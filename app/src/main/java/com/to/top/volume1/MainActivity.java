package com.to.top.volume1;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;

public class MainActivity extends AppCompatActivity {

    private EditText editTextSleepQuality, editTextActivityLevel;
    private AppCompatButton btnCalculate, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textEnergyBankResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextSleepQuality = findViewById(R.id.editTextSleepQuality);
        editTextActivityLevel = findViewById(R.id.editTextActivityLevel);
        btnCalculate = findViewById(R.id.btnCalculateEnergyBank);
        btnCopy = findViewById(R.id.btnCopyEnergyBank);
        btnShare = findViewById(R.id.btnShareEnergyBank);
        btnReset = findViewById(R.id.btnResetEnergyBank);
        resultCard = findViewById(R.id.resultCardEnergyBank);
        textEnergyBankResult = findViewById(R.id.textEnergyBankResult);

        resultCard.setVisibility(View.VISIBLE);
        textEnergyBankResult.setText("Energy reserve score will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalculate.setOnClickListener(v -> calculateEnergyBank());
        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void calculateEnergyBank() {
        String sleepStr = editTextSleepQuality.getText().toString().trim();
        String activityStr = editTextActivityLevel.getText().toString().trim();

        if (sleepStr.isEmpty() || activityStr.isEmpty()) {
            Toast.makeText(this, "Enter both sleep quality and activity level.", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            int sleep = Integer.parseInt(sleepStr);
            int activity = Integer.parseInt(activityStr);

            if (sleep < 1 || sleep > 10 || activity < 1 || activity > 10) {
                resultText = "Sleep and activity must be 1–10.";
            } else {
                int score = (sleep * 7) + (activity * 3);
                if (score > 100) score = 100;
                resultText = "Energy Reserve Score: " + score + " / 100";
            }

            textEnergyBankResult.setText(resultText);
            btnCopy.setVisibility(resultText.startsWith("Energy Reserve Score:") ? View.VISIBLE : View.GONE);
            btnShare.setVisibility(resultText.startsWith("Energy Reserve Score:") ? View.VISIBLE : View.GONE);

        } catch (NumberFormatException e) {
            resultText = "Please enter valid numbers.";
            textEnergyBankResult.setText(resultText);
            btnCopy.setVisibility(View.GONE);
            btnShare.setVisibility(View.GONE);
        }
    }

    private void copyResult() {
        if (resultText.isEmpty() || !resultText.startsWith("Energy Reserve Score:")) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("EnergyBank Result", resultText);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        if (resultText.isEmpty() || !resultText.startsWith("Energy Reserve Score:")) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(shareIntent, "Share Result"));
    }

    private void resetFields() {
        editTextSleepQuality.setText("");
        editTextActivityLevel.setText("");
        resultText = "";
        textEnergyBankResult.setText("Energy reserve score will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}