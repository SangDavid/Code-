package com.example.personalfinancetrackerapp;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.*;

public class DBHelper extends SQLiteOpenHelper {

    public static final String DATABASE_NAME = "Finance.db";

    public DBHelper(Context context) {
        super(context, DATABASE_NAME, null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE Transactions (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "amount REAL," +
                "category TEXT," +
                "date TEXT," +
                "type TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS Transactions");
        onCreate(db);
    }

    public int insertTransaction(double amount, String category, String date, String type) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues content = new ContentValues();
        content.put("amount", amount);
        content.put("category", category);
        content.put("date", date);
        content.put("type", type);
        int result = (int)db.insert("Transactions", null, content);
        return result;
    }

    public Cursor getAllTransactions() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM Transactions ORDER BY date DESC", null);
    }

    public int editTransaction(int id, double amount, String category, String date, String type) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("amount", amount);
        values.put("category", category);
        values.put("date", date);
        values.put("type", type);
        return db.update("Transactions", values, "id = ?", new String[]{String.valueOf(id)});
    }

    public int deleteTransaction(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        return db.delete("Transactions", "id = ?", new String[]{String.valueOf(id)});
    }

    public Cursor getReportData() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery(
                "SELECT " +
                        "SUM(CASE WHEN type = 'Income' THEN amount ELSE 0 END) as total_income, " +
                        "SUM(CASE WHEN type = 'Expense' THEN amount ELSE 0 END) as total_expense " +
                        "FROM transactions", null
        );
    }
}

