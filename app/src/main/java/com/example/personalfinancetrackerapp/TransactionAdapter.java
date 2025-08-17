package com.example.personalfinancetrackerapp;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.*;

import java.util.ArrayList;

public class TransactionAdapter extends ArrayAdapter<Transaction> {
    private Context context;
    private ArrayList<Transaction> transactions;
    private int selectedPosition = -1;

    public interface OnTransactionSelectListener {
        void onTransactionSelected(Transaction transaction, int position);
    }

    private OnTransactionSelectListener listener;

    public TransactionAdapter(Context context, ArrayList<Transaction> transactions, OnTransactionSelectListener listener) {
        super(context, 0, transactions);
        this.context = context;
        this.transactions = transactions;
        this.listener = listener;
    }

    public void setSelectedPosition(int position) {
        this.selectedPosition = position;
        notifyDataSetChanged();
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        Transaction t = transactions.get(position);

        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_transaction, parent, false);
        }

        TextView txtInfo = convertView.findViewById(R.id.txtTransactionInfo);
        RadioButton radioButton = convertView.findViewById(R.id.radioSelect);

        txtInfo.setText(t.getDate() + " - " + t.getType() + ": $" + t.getAmount() + " - " + t.getCategory());

        radioButton.setChecked(position == selectedPosition);

        View.OnClickListener selectListener = v -> {
            selectedPosition = position;
            notifyDataSetChanged();
            if (listener != null) {
                listener.onTransactionSelected(t, position);
            }
        };

        convertView.setOnClickListener(selectListener);
        radioButton.setOnClickListener(selectListener);

        return convertView;
    }
}
