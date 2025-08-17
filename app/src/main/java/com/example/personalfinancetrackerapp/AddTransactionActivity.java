package com.example.personalfinancetrackerapp;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;

public class AddTransactionActivity extends AppCompatActivity {
    EditText edtAmount, edtCategory, edtDate;
    RadioButton rbIncome, rbExpense;
    Button btnSave, btnBack;

    DBHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_transaction);

        db = new DBHelper(this);

        edtAmount = findViewById(R.id.edtAmount);
        edtCategory = findViewById(R.id.edtCategory);
        edtDate = findViewById(R.id.edtDate);
        rbIncome = findViewById(R.id.rbIncome);
        rbExpense = findViewById(R.id.rbExpense);
        btnSave = findViewById(R.id.btnSave);
        btnBack = findViewById(R.id.btnBack);

        btnSave.setOnClickListener(v -> {
            double amount = Double.parseDouble(edtAmount.getText().toString());
            String category = edtCategory.getText().toString();
            String date = edtDate.getText().toString();
            String type = rbIncome.isChecked() ? "Income" : "Expense";

            int result = db.insertTransaction(amount, category, date, type);
            if (result != -1) {
                Toast.makeText(this, "Saved!", Toast.LENGTH_SHORT).show();
            } else
                Toast.makeText(this, "Error!", Toast.LENGTH_SHORT).show();
        });

        btnBack.setOnClickListener(v -> {
            Intent intent = new Intent(AddTransactionActivity.this, MainActivity.class);
            startActivity(intent);
            finish();
        });

    }
}
