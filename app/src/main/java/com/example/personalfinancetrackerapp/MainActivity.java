package com.example.personalfinancetrackerapp;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        findViewById(R.id.btnAdd).setOnClickListener(v ->
                startActivity(new Intent(this, AddTransactionActivity.class)));

        findViewById(R.id.btnView).setOnClickListener(v ->
                startActivity(new Intent(this, ViewTransactionActivity.class)));

        findViewById(R.id.btnReport).setOnClickListener(v ->
                startActivity(new Intent(this, ReportActivity.class)));
    }
}
