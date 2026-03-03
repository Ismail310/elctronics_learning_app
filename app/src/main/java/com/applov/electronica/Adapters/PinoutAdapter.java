package com.applov.electronica.Adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.applov.electronica.Models.PinoutItem;
import com.applov.electronica.R;

import java.util.List;

public class PinoutAdapter extends RecyclerView.Adapter<PinoutAdapter.PinoutViewHolder>  {

    private List<PinoutItem> pinoutList;
    private OnPinoutClickListener listener;

    public interface OnPinoutClickListener {
        void onPinoutClick(PinoutItem pinout);
    }

    public PinoutAdapter(List<PinoutItem> pinoutList, OnPinoutClickListener listener) {
        this.pinoutList = pinoutList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public PinoutViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_pinouts, parent, false);
        return new PinoutViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PinoutViewHolder holder, int position) {
        PinoutItem pinout = pinoutList.get(position);
        holder.bind(pinout, listener);
    }

    @Override
    public int getItemCount() {
        return pinoutList.size();
    }

    static class PinoutViewHolder extends RecyclerView.ViewHolder {
        private ImageView ivIcon;
        private TextView tvName;
        private TextView tvDescription;

        public PinoutViewHolder(@NonNull View itemView) {
            super(itemView);
            ivIcon = itemView.findViewById(R.id.iv_pinout_icon);
            tvName = itemView.findViewById(R.id.tv_pinout_name);
            tvDescription = itemView.findViewById(R.id.tv_pinout_description);
        }

        public void bind(PinoutItem pinout, OnPinoutClickListener listener) {
            tvName.setText(pinout.getName());
            tvDescription.setText(pinout.getDescription());
            ivIcon.setImageResource(pinout.getIconResId());

            itemView.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onPinoutClick(pinout);
                }
            });
        }
    }

}
