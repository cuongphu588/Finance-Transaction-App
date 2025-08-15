package com.example.question2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.Button;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class AddTransactionActivity extends AppCompatActivity {
    private EditText et_AddAmount;
    private EditText et_AddCategory;
    private EditText et_AddDate;
    private RadioButton rb_income;
    private RadioButton rb_expense;
    private RadioGroup rg_type;
    private Button btn_Save;
    private Button btn_Exit;
    DBHelper dbhelper = new DBHelper(this);

    private int editID = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_transaction);

        et_AddAmount = (EditText) findViewById(R.id.edittextAddAmount);
        et_AddCategory = (EditText) findViewById(R.id.edittextAddCategory);
        et_AddDate = (EditText) findViewById(R.id.edittextAddDate);
        rg_type = (RadioGroup) findViewById(R.id.rgType);
        rb_income = (RadioButton) findViewById(R.id.radio_income);
        rb_expense = (RadioButton) findViewById(R.id.radio_expense);
        btn_Save = (Button) findViewById(R.id.buttonSave);
        btn_Exit = (Button) findViewById(R.id.buttonExit);

        Intent intent = getIntent();
        if (intent.hasExtra("id")){
            editID = intent.getIntExtra("id", -1);
            Transaction tran = dbhelper.getTransactionById(editID);
            et_AddAmount.setText(String.valueOf(intent.getDoubleExtra("amount", 0)));
            et_AddCategory.setText(intent.getStringExtra("category"));
            et_AddDate.setText(intent.getStringExtra("date"));
            String type = intent.getStringExtra("type");
            if (type.equals("Income"))
                rg_type.check(R.id.radio_income);
            else
                rg_type.check(R.id.radio_expense);
        }


        btn_Save.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String amountStr = et_AddAmount.getText().toString();
                String categoryStr = et_AddCategory.getText().toString();
                String dateStr = et_AddDate.getText().toString();
                int selectedId = rg_type.getCheckedRadioButtonId();

                if (amountStr.isEmpty() || categoryStr.isEmpty() || dateStr.isEmpty()) {
                    Toast.makeText(getApplicationContext(), "Please enter all values", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (selectedId == -1){
                    Toast.makeText(getApplicationContext(), "Please select type", Toast.LENGTH_SHORT).show();
                    return;
                }


                Transaction tran = new Transaction();
                tran.setAmount(Double.parseDouble(et_AddAmount.getText().toString()));
                tran.setCategory(et_AddCategory.getText().toString());
                tran.setDate(et_AddDate.getText().toString());
                String type = ((RadioButton) findViewById(rg_type.getCheckedRadioButtonId())).getText().toString();
                tran.setType(type);
                if (tran.getType().equals("Income"))
                    rg_type.check(R.id.radio_income);
                else
                    rg_type.check(R.id.radio_expense);

                if (editID != -1) {
                    tran.setId(editID);
                    dbhelper.updateTransaction(tran);
                    Toast.makeText(getApplicationContext(), "Update Successfully", Toast.LENGTH_LONG).show();
                    Intent intent = new Intent(AddTransactionActivity.this, ViewTransactionActivity.class);
                    startActivity(intent);
                    finish();

                }else {
                    if (dbhelper.insertTransaction(tran, type) > 0) {
                        Toast.makeText(getApplicationContext(), "Save Successfully", Toast.LENGTH_LONG).show();
                        et_AddAmount.setText("");
                        et_AddAmount.requestFocus();
                        et_AddCategory.setText("");
                        et_AddDate.setText("");
                        rg_type.clearCheck();
                    }
                }
            }
        });

        btn_Exit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

    }
}