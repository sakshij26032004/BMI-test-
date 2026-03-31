package com.example.bmiexamples;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.TextView;

import java.util.List;

public class HistoryAdapter extends BaseAdapter {

    private Context context;
    private List<String> recordList;
    private OnDeleteClickListener deleteClickListener;

    public interface OnDeleteClickListener {
        void onDelete(int position);
    }

    public HistoryAdapter(Context context, List<String> recordList, OnDeleteClickListener listener) {
        this.context = context;
        this.recordList = recordList;
        this.deleteClickListener = listener;
    }

    @Override
    public int getCount() { return recordList.size(); }

    @Override
    public Object getItem(int position) { return recordList.get(position); }

    @Override
    public long getItemId(int position) { return position; }

    @Override
    public View getView(final int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.history_item, parent, false);
        }

        TextView tvRecord = convertView.findViewById(R.id.tvRecord);
        Button btnDelete = convertView.findViewById(R.id.btnDeleteRecord);

        tvRecord.setText(recordList.get(position));

        btnDelete.setOnClickListener(v -> {
            if (deleteClickListener != null) {
                deleteClickListener.onDelete(position);
            }
        });

        return convertView;
    }
}