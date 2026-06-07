package com.homebudget.app;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity implements ExpenseAdapter.OnBudgetChangeListener {

    private RecyclerView recyclerView;
    private ExpenseAdapter adapter;
    private List<ExpenseItem> currentExpenseList;
    private TextView textTotalExpenses;
    private Button btnPeriod1, btnPeriod2, btnSaveData;

    @Override
    protected void BundleSavedInstance(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        textTotalExpenses = findViewById(R.id.textTotalExpenses);
        btnPeriod1 = findViewById(R.id.btnPeriod1);
        btnPeriod2 = findViewById(R.id.btnPeriod2);
        btnSaveData = findViewById(R.id.btnSaveData);
        recyclerView = findViewById(R.id.recyclerViewExpenses);
        
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Start initialized on standard Period 1 template fields
        loadBudgetPeriod(1);

        btnPeriod1.setOnClickListener(v -> loadBudgetPeriod(1));
        btnPeriod2.setOnClickListener(v -> loadBudgetPeriod(2));
        btnSaveData.setOnClickListener(v -> {
            // Simulated local memory save operations
            Toast.makeText(MainActivity.this, "Monthly Logs Successfully Encoded!", Toast.LENGTH_SHORT).show();
        });
    }

    private void loadBudgetPeriod(int period) {
        currentExpenseList = new ArrayList<>();

        if (period == 1) {
            btnPeriod1.setBackgroundTintList(getColorStateList(R.color.purple_500));
            btnPeriod2.setBackgroundTintList(getColorStateList(R.color.teal_200));
            
            // Cleaned recurrent house expenditures matching your baseline data
            currentExpenseList.add(new ExpenseItem("LOKI'S TUITION", "FTP MONTHLY", 3000.0, false, ""));
            currentExpenseList.add(new ExpenseItem("GROCERY", "Essentials", 2500.0, false, ""));
            currentExpenseList.add(new ExpenseItem("NANNY'S SALARY", "Domestic Help", 2500.0, false, ""));
            currentExpenseList.add(new ExpenseItem("CREDIT CARD", "Minimum / Utility payments", 750.0, false, ""));
            currentExpenseList.add(new ExpenseItem("ST. PETER", "Plan Amortization", 500.0, false, ""));
            currentExpenseList.add(new ExpenseItem("ALLOWANCE", "Family Allowance", 1000.0, false, ""));
            currentExpenseList.add(new ExpenseItem("MOTOR GAS", "Fuel allocations", 0.0, false, ""));
            currentExpenseList.add(new ExpenseItem("FICCO LOAN", "Regular standard deduction", 3500.0, false, ""));
        } else {
            btnPeriod2.setBackgroundTintList(getColorStateList(R.color.purple_500));
            btnPeriod1.setBackgroundTintList(getColorStateList(R.color.teal_200));

            // Period 2 Standard Setup
            currentExpenseList.add(new ExpenseItem("LOKI'S TUITION", "FTP MID-MONTH", 3000.0, false, ""));
            currentExpenseList.add(new ExpenseItem("GROCERY", "Mid-Month Run", 3000.0, false, ""));
            currentExpenseList.add(new ExpenseItem("NANNY'S SALARY", "Domestic Help", 2500.0, false, ""));
            currentExpenseList.add(new ExpenseItem("CREDIT CARD", "Statement balances", 1500.0, false, ""));
            currentExpenseList.add(new ExpenseItem("ST. PETER", "Plan Amortization", 500.0, false, ""));
            currentExpenseList.add(new ExpenseItem("MAYA CREDIT", "Micro-wallet balancing", 0.0, false, ""));
            currentExpenseList.add(new ExpenseItem("HAIRCUT / MISC", "Personal maintenance", 500.0, false, ""));
        }

        adapter = new ExpenseAdapter(currentExpenseList, this);
        recyclerView.setAdapter(adapter);
        onBudgetChanged();
    }

    @Override
    public void onBudgetChanged() {
        double total = 0;
        for (ExpenseItem item : currentExpenseList) {
            total += item.getAmount();
        }
        // Updates display amount automatically while typing numbers
        textTotalExpenses.setText(String.format("Total Household Budget: ₱%.2f", total));
    }
}