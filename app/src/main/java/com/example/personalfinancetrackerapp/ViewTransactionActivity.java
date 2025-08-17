package com.example.personalfinancetrackerapp;

import android.content.Intent;
import android.database.Cursor;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import android.content.Intent;

public class ViewTransactionActivity extends AppCompatActivity {
    ListView listView;
    Button btnEdit, btnDelete, btnBack;
    DBHelper db;
    ArrayList<Transaction> transactionList;
    TransactionAdapter adapter;
    Transaction selectedTransaction = null;
    int selectedPosition = -1;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_transaction);

        listView = findViewById(R.id.listTransactions);
        btnEdit = findViewById(R.id.btnEdit);
        btnDelete = findViewById(R.id.btnDelete);
        btnBack = findViewById(R.id.btnBack);

        db = new DBHelper(this);
        transactionList = new ArrayList<>();

        loadTransactions();

        listView.setOnItemClickListener((parent, view, position, id) -> {
            selectedTransaction = transactionList.get(position);
            selectedPosition = position;
            adapter.setSelectedPosition(selectedPosition);
            adapter.notifyDataSetChanged();

            btnEdit.setEnabled(true);
            btnDelete.setEnabled(true);
        });

        btnEdit.setOnClickListener(v -> {
            if (selectedTransaction != null) {
                Intent intent = new Intent(ViewTransactionActivity.this, EditTransactionActivity.class);
                intent.putExtra("id", selectedTransaction.getId());
                intent.putExtra("amount", selectedTransaction.getAmount());
                intent.putExtra("category", selectedTransaction.getCategory());
                intent.putExtra("date", selectedTransaction.getDate());
                intent.putExtra("type", selectedTransaction.getType());
                startActivity(intent);
            }
        });

        btnDelete.setOnClickListener(v -> {
            if (selectedTransaction != null) {
                int result = db.deleteTransaction(selectedTransaction.getId());
                if (result > 0) {
                    Toast.makeText(this, "Deleted", Toast.LENGTH_SHORT).show();
                    reloadList();
                } else {
                    Toast.makeText(this, "Delete failed", Toast.LENGTH_SHORT).show();
                }
            }
        });

        btnBack.setOnClickListener(v -> {
            Intent intent = new Intent(ViewTransactionActivity.this, MainActivity.class);
            startActivity(intent);
            finish();
        });

        btnEdit.setEnabled(false);
        btnDelete.setEnabled(false);
    }

    private void loadTransactions() {
        transactionList.clear();
        Cursor c = db.getAllTransactions();
        while (c.moveToNext()) {
            transactionList.add(new Transaction(
                    c.getInt(0),
                    c.getDouble(1),
                    c.getString(2),
                    c.getString(3),
                    c.getString(4)
            ));
        }
        adapter = new TransactionAdapter(this, transactionList, (transaction, position) -> {
            selectedTransaction = transaction;
            btnEdit.setEnabled(true);
            btnDelete.setEnabled(true);
        });
        listView.setAdapter(adapter);
    }

    private void reloadList() {
        loadTransactions();
        selectedTransaction = null;
        adapter.setSelectedPosition(-1);
        btnEdit.setEnabled(false);
        btnDelete.setEnabled(false);
    }
}


