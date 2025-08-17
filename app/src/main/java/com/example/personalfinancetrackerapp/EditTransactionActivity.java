package com.example.personalfinancetrackerapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class EditTransactionActivity extends AppCompatActivity {
    EditText edtAmount, edtCategory, edtDate;
    RadioButton rbIncome, rbExpense;
    Button btnUpdate, btnBack;
    DBHelper db;
    int transactionId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_transaction);

        edtAmount = findViewById(R.id.edtAmount);
        edtCategory = findViewById(R.id.edtCategory);
        edtDate = findViewById(R.id.edtDate);
        rbIncome = findViewById(R.id.rbIncome);
        rbExpense = findViewById(R.id.rbExpense);
        btnUpdate = findViewById(R.id.btnUpdate);
        btnBack = findViewById(R.id.btnBack);

        db = new DBHelper(this);

        transactionId = getIntent().getIntExtra("id", -1);
        double amount = getIntent().getDoubleExtra("amount", 0);
        String category = getIntent().getStringExtra("category");
        String date = getIntent().getStringExtra("date");
        String type = getIntent().getStringExtra("type");

        edtAmount.setText(String.valueOf(amount));
        edtCategory.setText(category);
        edtDate.setText(date);

        if (type != null) {
            if (type.equalsIgnoreCase("income")) {
                rbIncome.setChecked(true);
            } else if (type.equalsIgnoreCase("expense")) {
                rbExpense.setChecked(true);
            }
        }

        btnUpdate.setOnClickListener(v -> {
            double updatedAmount = Double.parseDouble(edtAmount.getText().toString());
            String updatedCategory = edtCategory.getText().toString();
            String updatedDate = edtDate.getText().toString();
            String updatedType = rbIncome.isChecked() ? "Income" : "Expense";

            int result = db.editTransaction(transactionId, updatedAmount, updatedCategory, updatedDate, updatedType);
            if (result > 0) {
                Toast.makeText(this, "Updated successfully", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, "Update failed", Toast.LENGTH_SHORT).show();
            }
        });

        btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(v -> {
            Intent intent = new Intent(EditTransactionActivity.this, ViewTransactionActivity.class);
            startActivity(intent);
            finish();
        });

    }
}
