package com.applov.electronica;


import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.applov.electronica.Activities.CapacitorActivity;
import com.applov.electronica.Activities.ComponentActivity;
import com.applov.electronica.Activities.CurrentDividerActivity;
import com.applov.electronica.Activities.DigitalLogicActivity;
import com.applov.electronica.Activities.EquivalentResistanceActivity;
import com.applov.electronica.Activities.FilterDesignActivity;
import com.applov.electronica.Activities.FourierSeriesActivity;
import com.applov.electronica.Activities.FrequencyActivity;
import com.applov.electronica.Activities.InductorActivity;
import com.applov.electronica.Activities.OhmsCalcActivity;
import com.applov.electronica.Activities.OpAmpActivity;
import com.applov.electronica.Activities.PowerCalcActivity;
import com.applov.electronica.Activities.ResistorsCalcActivity;
import com.applov.electronica.Activities.TransformerActivity;
import com.applov.electronica.Activities.TransformsActivity;
import com.applov.electronica.Activities.TransmissionLineActivity;
import com.applov.electronica.Activities.VoltageDividerActivity;

import java.util.List;

public class CalculatorAdapter extends RecyclerView.Adapter<CalculatorAdapter.ViewHolder> {

    private List<CalculatorItem> calculatorItems;
    private Context context;

    public CalculatorAdapter(List<CalculatorItem> calculatorItems) {
        this.calculatorItems = calculatorItems;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        context = parent.getContext();
        View view = LayoutInflater.from(context).inflate(R.layout.item_calculator, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        CalculatorItem item = calculatorItems.get(position);
        holder.titleTextView.setText(item.getTitle());
        holder.descriptionTextView.setText(item.getDescription());
        holder.iconImageView.setImageResource(item.getIconResourceId());

        // Handle click events
        holder.itemView.setOnClickListener(v -> {
            Intent intent = null;
            String title = item.getTitle();

            switch (title) {
                case "Ohm's Law":
                    intent = new Intent(context, OhmsCalcActivity.class);
                    break;
                case "LED Resistor":
                    intent = new Intent(context, ResistorsCalcActivity.class);
                    break;
                case "Voltage Divider":
                    intent = new Intent(context, VoltageDividerActivity.class);
                    break;
                case "Frequency":
                    intent = new Intent(context, FrequencyActivity.class);
                    break;
                case "Power Calc":
                    intent = new Intent(context, PowerCalcActivity.class);
                    break;
                case "Component":
                    intent = new Intent(context, ComponentActivity.class);
                    break;
                case "Fourier Series":
                    intent = new Intent(context, FourierSeriesActivity.class);
                    break;
                case "Transforms":
                    intent = new Intent(context, TransformsActivity.class);
                    break;
                case "Current Divider":
                    intent = new Intent(context, CurrentDividerActivity.class);
                    break;
                case "Equivalent R":
                    intent = new Intent(context, EquivalentResistanceActivity.class);
                    break;
                case "Capacitor":
                    intent = new Intent(context, CapacitorActivity.class);
                    break;
                case "Inductor":
                    intent = new Intent(context, InductorActivity.class);
                    break;
                case "Transformer":
                    intent = new Intent(context, TransformerActivity.class);
                    break;
                case "Filter Design":
                    intent = new Intent(context, FilterDesignActivity.class);
                    break;
                case "Op-Amp":
                    intent = new Intent(context, OpAmpActivity.class);
                    break;
                case "Transmission Line":
                    intent = new Intent(context, TransmissionLineActivity.class);
                    break;
                case "Digital Logic":
                    intent = new Intent(context, DigitalLogicActivity.class);
                    break;
            }

            if (intent != null) {
                context.startActivity(intent);
            }
        });
    }

    @Override
    public int getItemCount() {
        return calculatorItems.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView titleTextView;
        TextView descriptionTextView;
        ImageView iconImageView;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            titleTextView = itemView.findViewById(R.id.text_title);
            descriptionTextView = itemView.findViewById(R.id.text_description);
            iconImageView = itemView.findViewById(R.id.image_icon);
        }
    }
}





//import android.content.Context;
//import android.view.LayoutInflater;
//import android.view.View;
//import android.view.ViewGroup;
//import android.widget.ImageView;
//import android.widget.TextView;
//
//import androidx.annotation.NonNull;
//import androidx.recyclerview.widget.RecyclerView;
//
//import java.util.List;
//
//public class CalculatorAdapter extends RecyclerView.Adapter<CalculatorAdapter.CalculatorViewHolder> {
//
//    private List<CalculatorItem> calculatorItems;
//    private Context context;
//
//    public CalculatorAdapter(List<CalculatorItem> calculatorItems) {
//        this.calculatorItems = calculatorItems;
//    }
//
//    @NonNull
//    @Override
//    public CalculatorViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
//        context = parent.getContext();
//        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_calculator, parent, false);
//        return new CalculatorViewHolder(view);
//    }
//
//    @Override
//    public void onBindViewHolder(@NonNull CalculatorViewHolder holder, int position) {
//        CalculatorItem currentItem = calculatorItems.get(position);
//        holder.bind(currentItem);
//    }
//
//    @Override
//    public int getItemCount() {
//        return calculatorItems.size();
//    }
//
//    public static class CalculatorViewHolder extends RecyclerView.ViewHolder {
//        private ImageView iconCalculator;
//        private TextView textCalculatorName;
//        private TextView textCalculatorDescription;
//
//        public CalculatorViewHolder(@NonNull View itemView) {
//            super(itemView);
//            iconCalculator = itemView.findViewById(R.id.icon_calculator);
//            textCalculatorName = itemView.findViewById(R.id.text_calculator_name);
//            textCalculatorDescription = itemView.findViewById(R.id.text_calculator_description);
//        }
//
//        public void bind(CalculatorItem calculatorItem) {
//            textCalculatorName.setText(calculatorItem.getTitle());
//            textCalculatorDescription.setText(calculatorItem.getDescription());
//            iconCalculator.setImageResource(calculatorItem.getIconResourceId());
//        }
//    }
//}