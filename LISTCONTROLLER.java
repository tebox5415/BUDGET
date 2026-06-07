package com.homebudget.app;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class ExpenseAdapter extends RecyclerView.Adapter<ExpenseAdapter.ExpenseViewHolder> {

    private List<ExpenseItem> items;
    private OnBudgetChangeListener changeListener;

    public interface OnBudgetChangeListener {
        void onBudgetChanged();
    }

    public ExpenseAdapter(List<ExpenseItem> items, OnBudgetChangeListener changeListener) {
        this.items = items;
        this.changeListener = changeListener;
    }

    @NonNull
    @Override
    public ExpenseViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_expense, parent, false);
        return new ExpenseViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ExpenseViewHolder holder, int position) {
        ExpenseItem item = items.get(position);

        holder.textCategory.setText(item.getCategory());
        holder.checkboxStatus.setChecked(item.isPaid());
        holder.editParticulars.setText(item.getParticulars());
        holder.editAmount.setText(item.getAmount() == 0 ? "" : String.valueOf(item.getAmount()));
        holder.editRemarks.setText(item.getRemarks());

        // Status checkbox listener
        holder.checkboxStatus.setOnCheckedChangeListener((buttonView, isChecked) -> {
            item.setPaid(isChecked);
            changeListener.onBudgetChanged();
        });

        // Real-time amount typing calculator update
        holder.editAmount.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {}
            @Override
            public void afterTextChanged(Editable s) {
                try {
                    double val = s.toString().isEmpty() ? 0.0 : Double.parseDouble(s.toString());
                    item.setAmount(val);
                    changeListener.onBudgetChanged();
                } catch (NumberFormatException ignored) {}
            }
        });
    }

    @Override
    public int getItemCount() { return items.size(); }

    static class ExpenseViewHolder extends RecyclerView.ViewHolder {
        TextView textCategory;
        CheckBox checkboxStatus;
        EditText editParticulars, editAmount, editRemarks;

        public ExpenseViewHolder(@NonNull View itemView) {
            super(itemView);
            textCategory = itemView.findViewById(R.id.textCategory);
            checkboxStatus = itemView.findViewById(R.id.checkboxStatus);
            editParticulars = itemView.findViewById(R.id.editParticulars);
            editAmount = itemView.findViewById(R.id.editAmount);
            editRemarks = itemView.findViewById(R.id.editRemarks);
        }
    }
}