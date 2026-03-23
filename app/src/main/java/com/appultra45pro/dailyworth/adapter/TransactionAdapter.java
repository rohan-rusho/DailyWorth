package com.appultra45pro.dailyworth.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.appultra45pro.dailyworth.R;
import com.appultra45pro.dailyworth.model.ExpenseModel;
import com.appultra45pro.dailyworth.model.IncomeModel;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class TransactionAdapter extends RecyclerView.Adapter<TransactionAdapter.ViewHolder> {

    private List<Object> transactions = new ArrayList<>();
    private OnTransactionClickListener listener;

    public interface OnTransactionClickListener {
        void onEdit(Object transaction);
        void onDelete(Object transaction);
    }

    public void setTransactions(List<Object> transactions) {
        this.transactions = transactions;
        notifyDataSetChanged();
    }

    public void setOnTransactionClickListener(OnTransactionClickListener listener) {
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_transaction, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Object item = transactions.get(position);
        SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault());

        if (item instanceof IncomeModel) {
            IncomeModel income = (IncomeModel) item;
            holder.tvTitle.setText(income.getSource());
            holder.tvDate.setText(sdf.format(new Date(income.getDatetime())));
            holder.tvAmount.setText("+$" + String.format("%.2f", income.getAmount()));
            holder.tvAmount.setTextColor(ContextCompat.getColor(holder.itemView.getContext(), R.color.income_green));
            holder.ivTypeIcon.setImageResource(android.R.drawable.ic_input_add);
            holder.ivTypeIcon.setColorFilter(ContextCompat.getColor(holder.itemView.getContext(), R.color.income_green));
        } else if (item instanceof ExpenseModel) {
            ExpenseModel expense = (ExpenseModel) item;
            holder.tvTitle.setText(expense.getCategory());
            holder.tvDate.setText(sdf.format(new Date(expense.getDatetime())));
            holder.tvAmount.setText("-$" + String.format("%.2f", expense.getAmount()));
            holder.tvAmount.setTextColor(ContextCompat.getColor(holder.itemView.getContext(), R.color.expense_red));
            holder.ivTypeIcon.setImageResource(android.R.drawable.ic_delete);
            holder.ivTypeIcon.setColorFilter(ContextCompat.getColor(holder.itemView.getContext(), R.color.expense_red));
        }

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) listener.onEdit(item);
        });
        
        holder.itemView.setOnLongClickListener(v -> {
            if (listener != null) listener.onDelete(item);
            return true;
        });
    }

    @Override
    public int getItemCount() {
        return transactions.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvDate, tvAmount;
        ImageView ivTypeIcon;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvTitle);
            tvDate = itemView.findViewById(R.id.tvDate);
            tvAmount = itemView.findViewById(R.id.tvAmount);
            ivTypeIcon = itemView.findViewById(R.id.ivTypeIcon);
        }
    }
}