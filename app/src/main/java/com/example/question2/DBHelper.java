package com.example.question2;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteOpenHelper;
import android.database.sqlite.SQLiteDatabase;


import androidx.annotation.Nullable;

import java.util.ArrayList;

public class DBHelper extends SQLiteOpenHelper {

    public DBHelper(@Nullable Context context) {
        super(context, "mydb11", null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase sqLiteDatabase) {
        sqLiteDatabase.execSQL("CREATE TABLE Transactions("+
                "id INTEGER PRIMARY KEY AUTOINCREMENT,"+
                "amount REAL,"+
                "category TEXT,"+
                "date TEXT,"+
                "type TEXT);");

    }

    @Override
    public void onUpgrade(SQLiteDatabase sqLiteDatabase, int i, int i1) {
        sqLiteDatabase.execSQL("DROP TABLE IF EXISTS Transactions");
        onCreate(sqLiteDatabase);
    }

    public long insertTransaction(Transaction tran, String type) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("amount", tran.getAmount());
        values.put("category", tran.getCategory());
        values.put("date", tran.getDate());
        values.put("type", tran.getType());
        long result = db.insert("Transactions", null, values);
        return result;
    }

    public void updateTransaction(Transaction tran) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("amount", tran.getAmount());
        values.put("category", tran.getCategory());
        values.put("date", tran.getDate());
        values.put("type", tran.getType());
        db.update("Transactions", values, "id=?", new String[]{String.valueOf(tran.getId())});
        db.close();
    }

    public int deleteTransaction(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete("Transactions", "id=?", new String[]{String.valueOf(id)});
        db.close();
        return id;
    }

    public Transaction getTransactionById(int id) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM Transactions WHERE id=?", new String[]{String.valueOf(id)});
        if (cursor.moveToFirst()) {
            Transaction tran = new Transaction();
            tran.setId(cursor.getInt(0));
            tran.setAmount(cursor.getDouble(1));
            tran.setCategory(cursor.getString(2));
            tran.setDate(cursor.getString(3));
            tran.setType(cursor.getString(4));
            cursor.close();
            return tran;
        }
        cursor.close();
        return null;
    }

    public ArrayList<Transaction> getAllTransactions() {
        ArrayList<Transaction> transactions = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM Transactions", null);
        if (cursor.moveToFirst()) {
            do {
                Transaction tran = new Transaction();
                tran.setId(cursor.getInt(0));
                tran.setAmount(cursor.getDouble(1));
                tran.setCategory(cursor.getString(2));
                tran.setDate(cursor.getString(3));
                tran.setType(cursor.getString(4));
                transactions.add(tran);
            } while (cursor.moveToNext());
        }
            cursor.close();
            return transactions;
    }

    public Report getReport(){
        double totalIncome = 0, totalExpense = 0;
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT type, SUM(amount) FROM Transactions GROUP BY type", null);
        if (cursor.moveToFirst()){
            do {
                String type = cursor.getString(0);
                double sum = cursor.getDouble(1);
                if (type.equals("Income"))
                    totalIncome = sum;
                else
                    totalExpense = sum;
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return new Report(totalIncome, totalExpense);
    }

    public class Report {
        public double totalIncome, totalExpense, balance;
        public Report(double totalIncome, double totalExpense){
            this.totalIncome = totalIncome;
            this.totalExpense = totalExpense;
            this.balance = totalIncome - totalExpense;
        }
    }

}
