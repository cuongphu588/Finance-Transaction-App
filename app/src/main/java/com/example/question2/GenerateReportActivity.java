package com.example.question2;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class GenerateReportActivity extends AppCompatActivity {
    private Button btn_Back;
    private TextView tv_Income;
    private TextView tv_Expense;
    private TextView tv_Balance;
    DBHelper dbhelper = new DBHelper(this);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_generate_report);

        tv_Income = (TextView) findViewById(R.id.textviewIncome);
        tv_Expense = (TextView) findViewById(R.id.textviewExpense);
        tv_Balance = (TextView) findViewById(R.id.textviewBalance);
        btn_Back = (Button) findViewById(R.id.buttonBack);

        DBHelper.Report report = dbhelper.getReport();
        tv_Income.setText("Income:" + "$" + String.format("%.2f", report.totalIncome));
        tv_Expense.setText("Expense:" + "$" + String.format("%.2f", report.totalExpense));
        tv_Balance.setText("Balance:" + "$" + String.format("%.2f", report.balance));



        btn_Back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });


    }
}