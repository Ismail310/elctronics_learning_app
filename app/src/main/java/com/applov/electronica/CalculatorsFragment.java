package com.applov.electronica;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class CalculatorsFragment extends Fragment {

    private RecyclerView recyclerView;
    private CalculatorAdapter calculatorAdapter;
    private Button btnGoPremium;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_calculators, container, false);

        recyclerView = view.findViewById(R.id.recycler_calculators);
        recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 2));

        btnGoPremium = view.findViewById(R.id.btn_go_premium);
        btnGoPremium.setOnClickListener(v -> {
            // Handle premium button click
            Toast.makeText(getContext(), "Premium features coming soon!", Toast.LENGTH_SHORT).show();
        });

        List<CalculatorItem> calculatorItems = getCalculatorItems();
        calculatorAdapter = new CalculatorAdapter(calculatorItems);
        recyclerView.setAdapter(calculatorAdapter);

        return view;
    }

    private List<CalculatorItem> getCalculatorItems() {
        List<CalculatorItem> items = new ArrayList<>();

        items.add(new CalculatorItem("Ohm's Law", "Calculate voltage, current, resistance", R.drawable.ic_ohms_law));
        items.add(new CalculatorItem("LED Resistor", "Calculate series resistor values", R.drawable.ic_led_resistor));
        items.add(new CalculatorItem("Voltage Divider", "Calculate output voltage", R.drawable.ic_voltage_divider));
        items.add(new CalculatorItem("Frequency", "Calculate frequency values", R.drawable.ic_frequency));
        items.add(new CalculatorItem("Power Calc", "Calculate power consumption", R.drawable.ic_power_calc));
        items.add(new CalculatorItem("Component", "Find component values", R.drawable.ic_component));

        // New calculators
        items.add(new CalculatorItem("Fourier Series", "Calculate Fourier series coefficients", R.drawable.ic_fourier_series));
        items.add(new CalculatorItem("Transforms", "Fourier, Laplace, Z transforms", R.drawable.ic_transforms));
        items.add(new CalculatorItem("Current Divider", "Calculate current distribution", R.drawable.ic_current_divider));
        items.add(new CalculatorItem("Equivalent R", "Series & parallel resistance", R.drawable.ic_equivalent_resistance));

        // Advanced calculators
        items.add(new CalculatorItem("Capacitor", "Capacitance and reactance calculations", R.drawable.ic_capacitor));
        items.add(new CalculatorItem("Inductor", "Inductance and reactance calculations", R.drawable.ic_indictor));
        items.add(new CalculatorItem("Transformer", "Transformer design calculations", R.drawable.ic_transformer));
        items.add(new CalculatorItem("Filter Design", "Active and passive filter design", R.drawable.ic_filter));
        items.add(new CalculatorItem("Op-Amp", "Operational amplifier calculations", R.drawable.ic_op_amp));
        items.add(new CalculatorItem("Transmission Line", "Transmission line analysis", R.drawable.ic_transmission_line));
        items.add(new CalculatorItem("Digital Logic", "Boolean algebra and logic gates", R.drawable.ic_digital_logic));

        return items;
    }
}