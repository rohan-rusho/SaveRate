package com.app.saverate;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;

public class MainActivity extends AppCompatActivity {

    private EditText editTextMonthly, editTextMonths;
    private AppCompatButton btnCalculate, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textSaveRateResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextMonthly = findViewById(R.id.editTextMonthly);
        editTextMonths = findViewById(R.id.editTextMonths);
        btnCalculate = findViewById(R.id.btnCalculateSave);
        btnCopy = findViewById(R.id.btnCopySave);
        btnShare = findViewById(R.id.btnShareSave);
        btnReset = findViewById(R.id.btnResetSave);
        resultCard = findViewById(R.id.resultCardSaveRate);
        textSaveRateResult = findViewById(R.id.textSaveRateResult);

        resultCard.setVisibility(View.VISIBLE);
        textSaveRateResult.setText("Total saved will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateTotal();
            }
        });

        btnCopy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                copyResult();
            }
        });

        btnShare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                shareResult();
            }
        });

        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetFields();
            }
        });
    }

    private void calculateTotal() {
        String monthlyStr = editTextMonthly.getText().toString().trim();
        String monthsStr = editTextMonths.getText().toString().trim();

        if (monthlyStr.isEmpty() || monthsStr.isEmpty()) {
            Toast.makeText(this, "Enter monthly saving and months.", Toast.LENGTH_SHORT).show();
            return;
        }

        double monthly, months;
        try {
            monthly = Double.parseDouble(monthlyStr.replaceAll("[^0-9.]", ""));
            months = Double.parseDouble(monthsStr.replaceAll("[^0-9.]", ""));
        } catch (Exception e) {
            Toast.makeText(this, "Enter valid numbers.", Toast.LENGTH_SHORT).show();
            return;
        }

        double totalSaved = monthly * months;
        resultText = String.format("Total saved: %.2f", totalSaved);
        textSaveRateResult.setText(resultText);
        btnCopy.setVisibility(View.VISIBLE);
        btnShare.setVisibility(View.VISIBLE);
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("SaveRate Result", resultText);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        if (resultText.isEmpty()) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(shareIntent, "Share Result"));
    }

    private void resetFields() {
        editTextMonthly.setText("");
        editTextMonths.setText("");
        resultText = "";
        textSaveRateResult.setText("Total saved will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}