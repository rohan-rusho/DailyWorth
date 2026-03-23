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

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class ExpenseAdapter extends RecyclerView.Adapter<ExpenseAdapter.ViewHolder> {

    private List<ExpenseModel> expenseList = new ArrayList<>();
    private OnExpenseClickListener listener;

    public interface OnExpenseClickListener {
        void onEdit(ExpenseModel expense);
        void onDelete(ExpenseModel expense);
    }

    public void setExpenseList(List<ExpenseModel> expenseList) {
        this.expenseList = expenseList;
        notifyDataSetChanged();
    }

    public void setOnExpenseClickListener(OnExpenseClickListener listener) {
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
        ExpenseModel expense = expenseList.get(position);
        SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault());

        holder.tvTitle.setText(expense.getCategory());
        holder.tvDate.setText(sdf.format(new Date(expense.getDatetime())));
        holder.tvAmount.setText("-$" + String.format(Locale.US, "%.2f", expense.getAmount()));
        holder.tvAmount.setTextColor(ContextCompat.getColor(holder.itemView.getContext(), R.color.expense_red));
        holder.ivTypeIcon.setImageResource(android.R.drawable.ic_delete);
        holder.ivTypeIcon.setColorFilter(ContextCompat.getColor(holder.itemView.getContext(), R.color.expense_red));

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) listener.onEdit(expense);
        });
        
        holder.itemView.setOnLongClickListener(v -> {
            if (listener != null) listener.onDelete(expense);
            return true;
        });
    }

    @Override
    public int getItemCount() {
        return expenseList.size();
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