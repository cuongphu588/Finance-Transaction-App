package com.example.question2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class ViewTransactionActivity extends AppCompatActivity {

    ArrayList<Transaction> transactions = new ArrayList<>();
    private int selectedPosition = -1;
    private ListView lvTransactions;
    private Button btn_Delete;
    private Button btn_Edit;
    private Button btn_ViewBack;
    private DBHelper dbhelper = new DBHelper(this);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_transaction);

        lvTransactions = (ListView) findViewById(R.id.listViewTransactions);
        btn_Delete = (Button) findViewById(R.id.buttonDelete);
        btn_Edit = (Button) findViewById(R.id.buttonEdit);
        btn_ViewBack = (Button) findViewById(R.id.buttonViewBack);

        transactions = dbhelper.getAllTransactions();
        lvTransactions.setChoiceMode(ListView.CHOICE_MODE_SINGLE);
        ArrayAdapter<Transaction> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_single_choice, transactions);
        lvTransactions.setAdapter(adapter);

        lvTransactions.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                selectedPosition = position;
            }
        });

        btn_Delete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(selectedPosition != AdapterView.INVALID_POSITION){
                    Transaction tran = transactions.get(selectedPosition);
                    if (dbhelper.deleteTransaction(tran.getId()) > 0){
                        transactions.remove(selectedPosition);
                        adapter.notifyDataSetChanged();
                        Toast.makeText(getApplicationContext(), "Delete Successfully", Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });

        btn_Edit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(selectedPosition != AdapterView.INVALID_POSITION){
                    Transaction tran = transactions.get(selectedPosition);
                    Intent intent = new Intent(ViewTransactionActivity.this, AddTransactionActivity.class);
                    intent.putExtra("id", tran.getId());
                    intent.putExtra("amount", tran.getAmount());
                    intent.putExtra("category", tran.getCategory());
                    intent.putExtra("date", tran.getDate());
                    intent.putExtra("type", tran.getType());
                    startActivity(intent);
                    finish();
                }else {
                    Toast.makeText(getApplicationContext(), "Please select a transaction", Toast.LENGTH_SHORT).show();
                }
            }
        });

        btn_ViewBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

    }
}