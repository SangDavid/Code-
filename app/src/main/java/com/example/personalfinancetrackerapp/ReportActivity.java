package com.example.personalfinancetrackerapp;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.view.View;
import android.widget.Button;

public class ReportActivity extends AppCompatActivity {
    TextView txtIncome, txtExpense, txtBalance;
    Button btnBack;
    DBHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_report);

        db = new DBHelper(this);

        txtIncome = findViewById(R.id.txtIncome);
        txtExpense = findViewById(R.id.txtExpense);
        txtBalance = findViewById(R.id.txtBalance);
        btnBack = findViewById(R.id.btnBack);
        loadReport();

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ReportActivity.this, MainActivity.class);
                startActivity(intent);
                finish();
            }
        });
    }

    private void loadReport() {
        Cursor cursor = db.getReportData();
        if (cursor != null && cursor.moveToFirst()) {
            double income = cursor.getDouble(cursor.getColumnIndexOrThrow("total_income"));
            double expense = cursor.getDouble(cursor.getColumnIndexOrThrow("total_expense"));
            double balance = income - expense;

            txtIncome.setText("Total Income: $" + String.format("%.2f", income));
            txtExpense.setText("Total Expense: $" + String.format("%.2f", expense));
            txtBalance.setText("Balance: $" + String.format("%.2f", balance));
        }
    }
}

