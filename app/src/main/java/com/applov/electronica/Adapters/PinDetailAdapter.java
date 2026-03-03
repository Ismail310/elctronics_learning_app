package com.applov.electronica.Adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.applov.electronica.Models.PinDetail;
import com.applov.electronica.R;

import java.util.List;

public class PinDetailAdapter extends RecyclerView.Adapter<PinDetailAdapter.PinDetailViewHolder>{

    private List<PinDetail> pinDetailList;

    public PinDetailAdapter(List<PinDetail> pinDetailList) {
        this.pinDetailList = pinDetailList;
    }

    @NonNull
    @Override
    public PinDetailViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_pin_detail, parent, false);
        return new PinDetailViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PinDetailViewHolder holder, int position) {
        PinDetail pinDetail = pinDetailList.get(position);
        holder.bind(pinDetail);
    }

    @Override
    public int getItemCount() {
        return pinDetailList.size();
    }


    static class PinDetailViewHolder extends RecyclerView.ViewHolder {
        private TextView tvPinNumber;
        private TextView tvPinName;
        private TextView tvPinFunction;
        private TextView tvPinVoltage;

        public PinDetailViewHolder(@NonNull View itemView) {
            super(itemView);
            tvPinNumber = itemView.findViewById(R.id.tv_pin_number);
            tvPinName = itemView.findViewById(R.id.tv_pin_name);
            tvPinFunction = itemView.findViewById(R.id.tv_pin_function);
            tvPinVoltage = itemView.findViewById(R.id.tv_pin_voltage);
        }

        public void bind(PinDetail pinDetail) {
            tvPinNumber.setText(String.valueOf(pinDetail.getPinNumber()));
            tvPinName.setText(pinDetail.getPinName());
            tvPinFunction.setText(pinDetail.getPinFunction());
            tvPinVoltage.setText(pinDetail.getVoltage());
        }
    }

}
