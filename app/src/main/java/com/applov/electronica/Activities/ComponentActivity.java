package com.applov.electronica.Activities;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.applov.electronica.R;

public class ComponentActivity extends AppCompatActivity {

    private RadioGroup radioGroupCalculatorType;
    private CardView cardCapacitor, cardInductor, cardResonant;
    // Capacitor fields
    private EditText editResistanceCap, editCapacitance, editFrequencyCap;
    // Inductor fields
    private EditText editResistanceInd, editInductance, editFrequencyInd;
    // Resonant fields
    private EditText editInductanceRes, editCapacitanceRes, editFrequencyRes;
    private Button btnCalculate, btnClear;
    private TextView textResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_component);

        initViews();
        setupClickListeners();
    }

    private void initViews() {
        radioGroupCalculatorType = findViewById(R.id.radio_group_calculator_type);

        cardCapacitor = findViewById(R.id.card_capacitor);
        cardInductor = findViewById(R.id.card_inductor);
        cardResonant = findViewById(R.id.card_resonant);

        // Capacitor fields
        editResistanceCap = findViewById(R.id.edit_resistance_cap);
        editCapacitance = findViewById(R.id.edit_capacitance);
        editFrequencyCap = findViewById(R.id.edit_frequency_cap);

        // Inductor fields
        editResistanceInd = findViewById(R.id.edit_resistance_ind);
        editInductance = findViewById(R.id.edit_inductance);
        editFrequencyInd = findViewById(R.id.edit_frequency_ind);

        // Resonant fields
        editInductanceRes = findViewById(R.id.edit_inductance_res);
        editCapacitanceRes = findViewById(R.id.edit_capacitance_res);
        editFrequencyRes = findViewById(R.id.edit_frequency_res);

        btnCalculate = findViewById(R.id.btn_calculate);
        btnClear = findViewById(R.id.btn_clear);
        textResult = findViewById(R.id.text_result);
    }

    private void setupClickListeners() {
        radioGroupCalculatorType.setOnCheckedChangeListener((group, checkedId) -> {
            showSelectedCalculator(checkedId);
        });

        btnCalculate.setOnClickListener(v -> performCalculation());
        btnClear.setOnClickListener(v -> clearAll());
    }

    private void showSelectedCalculator(int checkedId) {
        cardCapacitor.setVisibility(View.GONE);
        cardInductor.setVisibility(View.GONE);
        cardResonant.setVisibility(View.GONE);

        if (checkedId == R.id.radio_capacitor) {
            cardCapacitor.setVisibility(View.VISIBLE);
        } else if (checkedId == R.id.radio_inductor) {
            cardInductor.setVisibility(View.VISIBLE);
        } else if (checkedId == R.id.radio_resonant) {
            cardResonant.setVisibility(View.VISIBLE);
        }
    }

    private void performCalculation() {
        int selectedId = radioGroupCalculatorType.getCheckedRadioButtonId();

        if (selectedId == R.id.radio_capacitor) {
            calculateCapacitor();
        } else if (selectedId == R.id.radio_inductor) {
            calculateInductor();
        } else if (selectedId == R.id.radio_resonant) {
            calculateResonant();
        }
    }

    private void calculateCapacitor() {
        String resistanceStr = editResistanceCap.getText().toString();
        String capacitanceStr = editCapacitance.getText().toString();
        String frequencyStr = editFrequencyCap.getText().toString();

        try {
            StringBuilder result = new StringBuilder("RC Circuit Calculations:\n\n");

            if (!TextUtils.isEmpty(resistanceStr) && !TextUtils.isEmpty(capacitanceStr)) {
                double resistance = Double.parseDouble(resistanceStr);
                double capacitance = Double.parseDouble(capacitanceStr) * 1e-6; // Convert µF to F

                // Calculate time constant
                double timeConstant = resistance * capacitance;

                // Calculate cutoff frequency
                double cutoffFrequency = 1.0 / (2 * Math.PI * resistance * capacitance);

                result.append(String.format("Time Constant (τ): %.6f s\n", timeConstant));
                result.append(String.format("Cutoff Frequency: %.2f Hz\n", cutoffFrequency));
                result.append(String.format("Reactance at 1kHz: %.2f Ω\n",
                        1.0 / (2 * Math.PI * 1000 * capacitance)));

                editFrequencyCap.setText(String.format("%.2f", cutoffFrequency));
            }

            if (!TextUtils.isEmpty(frequencyStr) && !TextUtils.isEmpty(capacitanceStr)) {
                double frequency = Double.parseDouble(frequencyStr);
                double capacitance = Double.parseDouble(capacitanceStr) * 1e-6; // Convert µF to F

                // Calculate reactance
                double reactance = 1.0 / (2 * Math.PI * frequency * capacitance);

                result.append(String.format("Capacitive Reactance: %.2f Ω\n", reactance));
                result.append(String.format("Impedance magnitude: %.2f Ω\n", reactance));
            }

            textResult.setText(result.toString());

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid numbers", Toast.LENGTH_SHORT).show();
        }
    }

    private void calculateInductor() {
        String resistanceStr = editResistanceInd.getText().toString();
        String inductanceStr = editInductance.getText().toString();
        String frequencyStr = editFrequencyInd.getText().toString();

        try {
            StringBuilder result = new StringBuilder("RL Circuit Calculations:\n\n");

            if (!TextUtils.isEmpty(resistanceStr) && !TextUtils.isEmpty(inductanceStr)) {
                double resistance = Double.parseDouble(resistanceStr);
                double inductance = Double.parseDouble(inductanceStr) * 1e-3; // Convert mH to H

                // Calculate time constant
                double timeConstant = inductance / resistance;

                // Calculate cutoff frequency
                double cutoffFrequency = resistance / (2 * Math.PI * inductance);

                result.append(String.format("Time Constant (τ): %.6f s\n", timeConstant));
                result.append(String.format("Cutoff Frequency: %.2f Hz\n", cutoffFrequency));
                result.append(String.format("Reactance at 1kHz: %.2f Ω\n",
                        2 * Math.PI * 1000 * inductance));

                editFrequencyInd.setText(String.format("%.2f", cutoffFrequency));
            }

            if (!TextUtils.isEmpty(frequencyStr) && !TextUtils.isEmpty(inductanceStr)) {
                double frequency = Double.parseDouble(frequencyStr);
                double inductance = Double.parseDouble(inductanceStr) * 1e-3; // Convert mH to H

                // Calculate reactance
                double reactance = 2 * Math.PI * frequency * inductance;

                result.append(String.format("Inductive Reactance: %.2f Ω\n", reactance));
                result.append(String.format("Impedance magnitude: %.2f Ω\n", reactance));
            }

            textResult.setText(result.toString());

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid numbers", Toast.LENGTH_SHORT).show();
        }
    }

    private void calculateResonant() {
        String inductanceStr = editInductanceRes.getText().toString();
        String capacitanceStr = editCapacitanceRes.getText().toString();
        String frequencyStr = editFrequencyRes.getText().toString();

        try {
            StringBuilder result = new StringBuilder("LC Resonant Circuit:\n\n");

            if (!TextUtils.isEmpty(inductanceStr) && !TextUtils.isEmpty(capacitanceStr)) {
                double inductance = Double.parseDouble(inductanceStr) * 1e-3; // Convert mH to H
                double capacitance = Double.parseDouble(capacitanceStr) * 1e-6; // Convert µF to F

                // Calculate resonant frequency
                double resonantFrequency = 1.0 / (2 * Math.PI * Math.sqrt(inductance * capacitance));

                // Calculate characteristic impedance
                double characteristicImpedance = Math.sqrt(inductance / capacitance);

                // Calculate Q factor (assuming some resistance)
                double assumedResistance = 10.0; // 10 ohms
                double qFactor = (1.0 / assumedResistance) * Math.sqrt(inductance / capacitance);

                result.append(String.format("Resonant Frequency: %.2f Hz\n", resonantFrequency));
                result.append(String.format("Characteristic Impedance: %.2f Ω\n", characteristicImpedance));
                result.append(String.format("Q Factor (R=10Ω): %.2f\n", qFactor));
                result.append(String.format("Bandwidth: %.2f Hz\n", resonantFrequency / qFactor));

                editFrequencyRes.setText(String.format("%.2f", resonantFrequency));
            }

            if (!TextUtils.isEmpty(frequencyStr) && !TextUtils.isEmpty(inductanceStr)) {
                double frequency = Double.parseDouble(frequencyStr);
                double inductance = Double.parseDouble(inductanceStr) * 1e-3; // Convert mH to H

                // Calculate required capacitance
                double requiredCapacitance = 1.0 / (Math.pow(2 * Math.PI * frequency, 2) * inductance);

                result.append(String.format("Required Capacitance: %.2f µF\n",
                        requiredCapacitance * 1e6));

                editCapacitanceRes.setText(String.format("%.2f", requiredCapacitance * 1e6));
            }

            if (!TextUtils.isEmpty(frequencyStr) && !TextUtils.isEmpty(capacitanceStr)) {
                double frequency = Double.parseDouble(frequencyStr);
                double capacitance = Double.parseDouble(capacitanceStr) * 1e-6; // Convert µF to F

                // Calculate required inductance
                double requiredInductance = 1.0 / (Math.pow(2 * Math.PI * frequency, 2) * capacitance);

                result.append(String.format("Required Inductance: %.2f mH\n",
                        requiredInductance * 1000));

                editInductanceRes.setText(String.format("%.2f", requiredInductance * 1000));
            }

            textResult.setText(result.toString());

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid numbers", Toast.LENGTH_SHORT).show();
        }
    }

    private void clearAll() {
        // Clear capacitor fields
        editResistanceCap.setText("");
        editCapacitance.setText("");
        editFrequencyCap.setText("");

        // Clear inductor fields
        editResistanceInd.setText("");
        editInductance.setText("");
        editFrequencyInd.setText("");

        // Clear resonant fields
        editInductanceRes.setText("");
        editCapacitanceRes.setText("");
        editFrequencyRes.setText("");

        textResult.setText("");
    }

}