package com.example.fintrack;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {


    TextView txtTotal;
    ListView lstExpense;
    FloatingActionButton fabAdd;
    ArrayList<String> expenseList;
    ArrayAdapter<String> adapter;
    double total = 0.0;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txtTotal = findViewById(R.id.txtTotal);
        lstExpense = findViewById(R.id.lstExpense);
        fabAdd = findViewById(R.id.fabAdd);

        expenseList=new ArrayList<>();
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, expenseList);
        lstExpense.setAdapter(adapter);

        lstExpense.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
                builder.setTitle("Delete Expense");
                builder.setMessage("Are you sure you want to delete this expense ?");

                builder.setPositiveButton("Yes", (dialog, which) -> {
                    String item = expenseList.get(i);
                    String[] parts = item.split("\n");
                    String amountStr = parts[1].replace("\u20B9", "").trim();
                    double amount = Double.parseDouble(amountStr);
                    total -= amount;
                    txtTotal.setText("Total : \u20B9" + total);

                    expenseList.remove(i);
                    adapter.notifyDataSetChanged();

                    Toast.makeText(MainActivity.this, "Expense deleted!!", Toast.LENGTH_SHORT).show();
                });

                builder.setNegativeButton("No", null);
                builder.show();

            }
        });

        fabAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
                builder.setTitle("Add Expense");

                View dialogView = LayoutInflater.from(MainActivity.this).inflate(R.layout.add_expense_dialog, null);
                builder.setView(dialogView);

                EditText edtCategory = dialogView.findViewById(R.id.edtCategory);
                EditText edtNote = dialogView.findViewById(R.id.edtNote);
                EditText edtAmount = dialogView.findViewById(R.id.edtAmount);

                builder.setPositiveButton("Add", (dialogInterface, i) -> {
                    String category = edtCategory.getText().toString().trim();
                    String note = edtNote.getText().toString().trim();
                    String amountStr = edtAmount.getText().toString().trim();

                    if (!category.isEmpty() && !amountStr.isEmpty()) {
                        double amount = Double.parseDouble(amountStr);

                        expenseList.add(category + " | " + note + "\n\u20B9" + amount);
                        adapter.notifyDataSetChanged();

                        total += amount;
                        txtTotal.setText("Total : \u20B9" + total);
                    } else {
                        Toast.makeText(MainActivity.this, "Please fill all the required field!!", Toast.LENGTH_SHORT).show();
                    }
                });

                builder.setNegativeButton("Cancel", null);
                builder.show();
            }
        });

    }
}