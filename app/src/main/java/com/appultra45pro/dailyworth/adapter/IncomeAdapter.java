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
import com.appultra45pro.dailyworth.model.IncomeModel;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class IncomeAdapter extends RecyclerView.Adapter<IncomeAdapter.ViewHolder> {

    private List<IncomeModel> incomeList = new ArrayList<>();
    private OnIncomeClickListener listener;

    public interface OnIncomeClickListener {
        void onEdit(IncomeModel income);
        void onDelete(IncomeModel income);
    }

    public void setIncomeList(List<IncomeModel> incomeList) {
        this.incomeList = incomeList;
        notifyDataSetChanged();
    }

    public void setOnIncomeClickListener(OnIncomeClickListener listener) {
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
        IncomeModel income = incomeList.get(position);
        SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault());

        holder.tvTitle.setText(income.getSource());
        holder.tvDate.setText(sdf.format(new Date(income.getDatetime())));
        holder.tvAmount.setText("+$" + String.format(Locale.US, "%.2f", income.getAmount()));
        holder.tvAmount.setTextColor(ContextCompat.getColor(holder.itemView.getContext(), R.color.income_green));
        holder.ivTypeIcon.setImageResource(android.R.drawable.ic_input_add);
        holder.ivTypeIcon.setColorFilter(ContextCompat.getColor(holder.itemView.getContext(), R.color.income_green));

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) listener.onEdit(income);
        });
        
        holder.itemView.setOnLongClickListener(v -> {
            if (listener != null) listener.onDelete(income);
            return true;
        });
    }

    @Override
    public int getItemCount() {
        return incomeList.size();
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