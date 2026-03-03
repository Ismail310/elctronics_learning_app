package com.applov.electronica.Activities;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.applov.electronica.R;

public class TransformerActivity extends AppCompatActivity {

    private RadioGroup radioGroupTransformerType;
    private LinearLayout containerTurnsRatio, containerVoltageCurrent,
            containerPowerEfficiency, containerImpedanceMatching;

    // Turns Ratio fields
    private EditText editPrimaryTurns, editSecondaryTurns;

    // Voltage Current fields
    private EditText editPrimaryVoltage, editTurnsRatio, editSecondaryCurrent;

    // Power Efficiency fields
    private EditText editInputPower, editOutputPower, editEfficiency;

    // Impedance Matching fields
    private EditText editPrimaryImpedance, editSecondaryImpedance;

    private Button btnCalculate, btnClear;
    private TextView textFormula, textResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_transformer);

        initViews();
        setupClickListeners();
        updateFormula();
    }

    private void initViews() {
        // Radio Group
        radioGroupTransformerType = findViewById(R.id.radio_group_transformer_type);

        // Containers
        containerTurnsRatio = findViewById(R.id.container_turns_ratio);
        containerVoltageCurrent = findViewById(R.id.container_voltage_current);
        containerPowerEfficiency = findViewById(R.id.container_power_efficiency);
        containerImpedanceMatching = findViewById(R.id.container_impedance_matching);

        // Turns Ratio fields
        editPrimaryTurns = findViewById(R.id.edit_primary_turns);
        editSecondaryTurns = findViewById(R.id.edit_secondary_turns);

        // Voltage Current fields
        editPrimaryVoltage = findViewById(R.id.edit_primary_voltage);
        editTurnsRatio = findViewById(R.id.edit_turns_ratio);
        editSecondaryCurrent = findViewById(R.id.edit_secondary_current);

        // Power Efficiency fields
        editInputPower = findViewById(R.id.edit_input_power);
        editOutputPower = findViewById(R.id.edit_output_power);
        editEfficiency = findViewById(R.id.edit_efficiency);

        // Impedance Matching fields
        editPrimaryImpedance = findViewById(R.id.edit_primary_impedance);
        editSecondaryImpedance = findViewById(R.id.edit_secondary_impedance);

        // Buttons and TextViews
        btnCalculate = findViewById(R.id.btn_calculate);
        btnClear = findViewById(R.id.btn_clear);
        textFormula = findViewById(R.id.text_formula);
        textResult = findViewById(R.id.text_result);
    }

    private void setupClickListeners() {
        radioGroupTransformerType.setOnCheckedChangeListener((group, checkedId) -> {
            updateVisibility();
            updateFormula();
        });

        btnCalculate.setOnClickListener(v -> calculateTransformer());
        btnClear.setOnClickListener(v -> clearAll());
    }

    private void updateVisibility() {
        int selectedType = radioGroupTransformerType.getCheckedRadioButtonId();

        // Hide all containers first
        containerTurnsRatio.setVisibility(LinearLayout.GONE);
        containerVoltageCurrent.setVisibility(LinearLayout.GONE);
        containerPowerEfficiency.setVisibility(LinearLayout.GONE);
        containerImpedanceMatching.setVisibility(LinearLayout.GONE);

        // Show selected container
        if (selectedType == R.id.radio_turns_ratio) {
            containerTurnsRatio.setVisibility(LinearLayout.VISIBLE);
        } else if (selectedType == R.id.radio_voltage_current) {
            containerVoltageCurrent.setVisibility(LinearLayout.VISIBLE);
        } else if (selectedType == R.id.radio_power_efficiency) {
            containerPowerEfficiency.setVisibility(LinearLayout.VISIBLE);
        } else if (selectedType == R.id.radio_impedance_matching) {
            containerImpedanceMatching.setVisibility(LinearLayout.VISIBLE);
        }
    }

    private void updateFormula() {
        int selectedType = radioGroupTransformerType.getCheckedRadioButtonId();
        StringBuilder formula = new StringBuilder();

        formula.append("Transformer Formulas:\n\n");

        if (selectedType == R.id.radio_turns_ratio) {
            formula.append("TURNS RATIO CALCULATIONS\n");
            formula.append("═══════════════════════\n\n");
            formula.append("Turns Ratio (n):\n");
            formula.append("n = Np / Ns\n");
            formula.append("where:\n");
            formula.append("• Np = Primary turns\n");
            formula.append("• Ns = Secondary turns\n\n");
            formula.append("Voltage Relationship:\n");
            formula.append("Vs / Vp = Ns / Np = 1/n\n\n");
            formula.append("Current Relationship:\n");
            formula.append("Is / Ip = Np / Ns = n\n");

        } else if (selectedType == R.id.radio_voltage_current) {
            formula.append("VOLTAGE & CURRENT CALCULATIONS\n");
            formula.append("═══════════════════════════════\n\n");
            formula.append("Secondary Voltage:\n");
            formula.append("Vs = Vp × (Ns / Np)\n");
            formula.append("Vs = Vp / n\n\n");
            formula.append("Primary Current:\n");
            formula.append("Ip = Is × (Ns / Np)\n");
            formula.append("Ip = Is / n\n\n");
            formula.append("Power Relationship:\n");
            formula.append("Pp = Ps (ideal transformer)\n");
            formula.append("Vp × Ip = Vs × Is\n");

        } else if (selectedType == R.id.radio_power_efficiency) {
            formula.append("POWER & EFFICIENCY CALCULATIONS\n");
            formula.append("═══════════════════════════════\n\n");
            formula.append("Efficiency:\n");
            formula.append("η = (Pout / Pin) × 100%\n\n");
            formula.append("Power Loss:\n");
            formula.append("Ploss = Pin - Pout\n\n");
            formula.append("Output Power:\n");
            formula.append("Pout = Pin × η\n\n");
            formula.append("Input Power:\n");
            formula.append("Pin = Pout / η\n\n");
            formula.append("Typical Efficiencies:\n");
            formula.append("• Small transformers: 85-95%\n");
            formula.append("• Power transformers: 95-99%\n");

        } else if (selectedType == R.id.radio_impedance_matching) {
            formula.append("IMPEDANCE MATCHING\n");
            formula.append("═══════════════════\n\n");
            formula.append("Impedance Transformation:\n");
            formula.append("Zp / Zs = (Np / Ns)²\n");
            formula.append("Zp / Zs = n²\n\n");
            formula.append("Turns Ratio for Matching:\n");
            formula.append("n = √(Zp / Zs)\n\n");
            formula.append("Reflected Impedance:\n");
            formula.append("Zp = Zs × n²\n");
            formula.append("Zs = Zp / n²\n\n");
            formula.append("Maximum Power Transfer:\n");
            formula.append("Occurs when Zp = Zs × n²\n");
        }

        textFormula.setText(formula.toString());
    }

    private void calculateTransformer() {
        int selectedType = radioGroupTransformerType.getCheckedRadioButtonId();

        try {
            if (selectedType == R.id.radio_turns_ratio) {
                calculateTurnsRatio();
            } else if (selectedType == R.id.radio_voltage_current) {
                calculateVoltageCurrent();
            } else if (selectedType == R.id.radio_power_efficiency) {
                calculatePowerEfficiency();
            } else if (selectedType == R.id.radio_impedance_matching) {
                calculateImpedanceMatching();
            }
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid numbers", Toast.LENGTH_SHORT).show();
        }
    }

    private void calculateTurnsRatio() {
        String primaryTurnsStr = editPrimaryTurns.getText().toString();
        String secondaryTurnsStr = editSecondaryTurns.getText().toString();

        if (TextUtils.isEmpty(primaryTurnsStr) || TextUtils.isEmpty(secondaryTurnsStr)) {
            Toast.makeText(this, "Please enter both primary and secondary turns", Toast.LENGTH_SHORT).show();
            return;
        }

        double primaryTurns = Double.parseDouble(primaryTurnsStr);
        double secondaryTurns = Double.parseDouble(secondaryTurnsStr);

        if (primaryTurns <= 0 || secondaryTurns <= 0) {
            Toast.makeText(this, "Turns must be positive numbers", Toast.LENGTH_SHORT).show();
            return;
        }

        double turnsRatio = primaryTurns / secondaryTurns;

        StringBuilder result = new StringBuilder();
        result.append("TURNS RATIO RESULTS\n");
        result.append("═══════════════════\n\n");
        result.append(String.format("Primary Turns (Np): %.0f\n", primaryTurns));
        result.append(String.format("Secondary Turns (Ns): %.0f\n", secondaryTurns));
        result.append(String.format("Turns Ratio (n = Np/Ns): %.4f : 1\n\n", turnsRatio));

        if (turnsRatio > 1) {
            result.append("Transformer Type: Step-down\n");
            result.append(String.format("Voltage Ratio: %.4f : 1 (step-down)\n", turnsRatio));
            result.append(String.format("Current Ratio: 1 : %.4f (step-up)\n", turnsRatio));
        } else if (turnsRatio < 1) {
            result.append("Transformer Type: Step-up\n");
            result.append(String.format("Voltage Ratio: %.4f : 1 (step-up)\n", turnsRatio));
            result.append(String.format("Current Ratio: 1 : %.4f (step-down)\n", turnsRatio));
        } else {
            result.append("Transformer Type: Isolation (1:1)\n");
            result.append("Voltage Ratio: 1 : 1\n");
            result.append("Current Ratio: 1 : 1\n");
        }

        result.append("\nVoltage Relationships:\n");
        result.append("If Vp = 100V, then:\n");
        result.append(String.format("Vs = %.2fV\n", 100.0 / turnsRatio));

        result.append("\nCurrent Relationships:\n");
        result.append("If Is = 1A, then:\n");
        result.append(String.format("Ip = %.4fA\n", 1.0 / turnsRatio));

        textResult.setText(result.toString());
    }
    private void calculateVoltageCurrent() {
        String primaryVoltageStr = editPrimaryVoltage.getText().toString();
        String turnsRatioStr = editTurnsRatio.getText().toString();
        String secondaryCurrentStr = editSecondaryCurrent.getText().toString();

        if (TextUtils.isEmpty(primaryVoltageStr) || TextUtils.isEmpty(turnsRatioStr)) {
            Toast.makeText(this, "Please enter primary voltage and turns ratio", Toast.LENGTH_SHORT).show();
            return;
        }

        double primaryVoltage = Double.parseDouble(primaryVoltageStr);
        double turnsRatio = Double.parseDouble(turnsRatioStr);

        if (turnsRatio <= 0) {
            Toast.makeText(this, "Turns ratio must be positive", Toast.LENGTH_SHORT).show();
            return;
        }

        double secondaryVoltage = primaryVoltage / turnsRatio;

        StringBuilder result = new StringBuilder();
        result.append("VOLTAGE & CURRENT RESULTS\n");
        result.append("═════════════════════════\n\n");
        result.append(String.format("Primary Voltage (Vp): %.2f V\n", primaryVoltage));
        result.append(String.format("Turns Ratio (n): %.4f\n", turnsRatio));
        result.append(String.format("Secondary Voltage (Vs): %.2f V\n\n", secondaryVoltage));

        if (!TextUtils.isEmpty(secondaryCurrentStr)) {
            double secondaryCurrent = Double.parseDouble(secondaryCurrentStr);
            double primaryCurrent = secondaryCurrent / turnsRatio;
            double power = secondaryVoltage * secondaryCurrent;

            result.append(String.format("Secondary Current (Is): %.4f A\n", secondaryCurrent));
            result.append(String.format("Primary Current (Ip): %.4f A\n", primaryCurrent));
            result.append(String.format("Power Transfer: %.2f W\n\n", power));

            result.append("Power Verification:\n");
            result.append(String.format("Primary Power: %.2f W\n", primaryVoltage * primaryCurrent));
            result.append(String.format("Secondary Power: %.2f W\n", secondaryVoltage * secondaryCurrent));
        }

        result.append("\nTransformer Analysis:\n");
            if (turnsRatio > 1) {
                result.append("Type: Step-down transformer\n");
                result.append("\nTransformer Analysis:\n");
            }
            if (turnsRatio > 1) {
                result.append("Type: Step-down transformer\n");
                result.append("• Voltage decreases\n");
                result.append("• Current increases\n");
            } else if (turnsRatio < 1) {
                result.append("Type: Step-up transformer\n");
                result.append("• Voltage increases\n");
                result.append("• Current decreases\n");
            } else {
                result.append("Type: Isolation transformer\n");
                result.append("• Voltage unchanged\n");
                result.append("• Current unchanged\n");
            }

            textResult.setText(result.toString());
    }
    private void calculatePowerEfficiency() {
        String inputPowerStr = editInputPower.getText().toString();
        String outputPowerStr = editOutputPower.getText().toString();
        String efficiencyStr = editEfficiency.getText().toString();

        if (TextUtils.isEmpty(inputPowerStr)) {
            Toast.makeText(this, "Please enter input power", Toast.LENGTH_SHORT).show();
            return;
        }

        double inputPower = Double.parseDouble(inputPowerStr);

        if (inputPower <= 0) {
            Toast.makeText(this, "Input power must be positive", Toast.LENGTH_SHORT).show();
            return;
        }

        StringBuilder result = new StringBuilder();
        result.append("POWER & EFFICIENCY RESULTS\n");
        result.append("══════════════════════════\n\n");
        result.append(String.format("Input Power (Pin): %.2f W\n", inputPower));

        // Calculate based on available inputs
        if (!TextUtils.isEmpty(outputPowerStr)) {
            double outputPower = Double.parseDouble(outputPowerStr);
            double efficiency = (outputPower / inputPower) * 100;
            double powerLoss = inputPower - outputPower;

            result.append(String.format("Output Power (Pout): %.2f W\n", outputPower));
            result.append(String.format("Efficiency (η): %.2f%%\n", efficiency));
            result.append(String.format("Power Loss: %.2f W\n\n", powerLoss));

            result.append("Power Analysis:\n");
            if (efficiency >= 95) {
                result.append("• Excellent efficiency (Power transformer grade)\n");
            } else if (efficiency >= 90) {
                result.append("• Good efficiency (Standard transformer)\n");
            } else if (efficiency >= 80) {
                result.append("• Fair efficiency (Small transformer)\n");
            } else {
                result.append("• Poor efficiency (Check for issues)\n");
            }

        } else if (!TextUtils.isEmpty(efficiencyStr)) {
            double efficiency = Double.parseDouble(efficiencyStr);

            if (efficiency <= 0 || efficiency > 100) {
                Toast.makeText(this, "Efficiency must be between 0 and 100%", Toast.LENGTH_SHORT).show();
                return;
            }

            double outputPower = inputPower * (efficiency / 100);
            double powerLoss = inputPower - outputPower;

            result.append(String.format("Efficiency (η): %.2f%%\n", efficiency));
            result.append(String.format("Output Power (Pout): %.2f W\n", outputPower));
            result.append(String.format("Power Loss: %.2f W\n\n", powerLoss));
        } else {
            // Show typical efficiency ranges
            result.append("\nTypical Efficiency Calculations:\n");
            double[] efficiencies = {85, 90, 95, 98};
            for (double eff : efficiencies) {
                double outPower = inputPower * (eff / 100);
                double loss = inputPower - outPower;
                result.append(String.format("At %.0f%% efficiency: Pout = %.2f W, Loss = %.2f W\n",
                        eff, outPower, loss));
            }
        }

        result.append("\nEfficiency Guidelines:\n");
        result.append("• Small transformers (< 100W): 85-95%\n");
        result.append("• Medium transformers (100W-10kW): 90-97%\n");
        result.append("• Large power transformers (> 10kW): 95-99%\n");
        result.append("• Distribution transformers: 98-99.5%\n");

        textResult.setText(result.toString());
    }

    private void calculateImpedanceMatching() {
        String primaryImpedanceStr = editPrimaryImpedance.getText().toString();
        String secondaryImpedanceStr = editSecondaryImpedance.getText().toString();

        if (TextUtils.isEmpty(primaryImpedanceStr) || TextUtils.isEmpty(secondaryImpedanceStr)) {
            Toast.makeText(this, "Please enter both primary and secondary impedances", Toast.LENGTH_SHORT).show();
            return;
        }

        double primaryImpedance = Double.parseDouble(primaryImpedanceStr);
        double secondaryImpedance = Double.parseDouble(secondaryImpedanceStr);

        if (primaryImpedance <= 0 || secondaryImpedance <= 0) {
            Toast.makeText(this, "Impedances must be positive", Toast.LENGTH_SHORT).show();
            return;
        }

        double impedanceRatio = primaryImpedance / secondaryImpedance;
        double turnsRatio = Math.sqrt(impedanceRatio);
        double primaryTurns = turnsRatio * 100; // Assuming 100 turns on secondary
        double secondaryTurns = 100;

        StringBuilder result = new StringBuilder();
        result.append("IMPEDANCE MATCHING RESULTS\n");
        result.append("══════════════════════════\n\n");
        result.append(String.format("Primary Impedance (Zp): %.2f Ω\n", primaryImpedance));
        result.append(String.format("Secondary Impedance (Zs): %.2f Ω\n", secondaryImpedance));
        result.append(String.format("Impedance Ratio (Zp/Zs): %.4f\n", impedanceRatio));
        result.append(String.format("Required Turns Ratio (n): %.4f : 1\n\n", turnsRatio));

        result.append("Suggested Turns Design:\n");
        result.append(String.format("Primary Turns: %.0f turns\n", primaryTurns));
        result.append(String.format("Secondary Turns: %.0f turns\n", secondaryTurns));
        result.append(String.format("Actual Turns Ratio: %.2f : 1\n\n", primaryTurns/secondaryTurns));

        // Power transfer analysis
        result.append("Power Transfer Analysis:\n");
        if (Math.abs(impedanceRatio - 1) < 0.1) {
            result.append("• Perfect impedance matching\n");
            result.append("• Maximum power transfer achieved\n");
        } else if (impedanceRatio > 1) {
            result.append("• Primary impedance higher than secondary\n");
            result.append("• Step-down impedance transformation\n");
        } else {
            result.append("• Secondary impedance higher than primary\n");
            result.append("• Step-up impedance transformation\n");
        }

        // Calculate reflection coefficient
        double reflectionCoeff = Math.abs((primaryImpedance - secondaryImpedance * impedanceRatio) /
                (primaryImpedance + secondaryImpedance * impedanceRatio));
        double vswr = (1 + reflectionCoeff) / (1 - reflectionCoeff);

        result.append(String.format("\nReflection Analysis:\n"));
        result.append(String.format("Reflection Coefficient: %.4f\n", reflectionCoeff));
        result.append(String.format("VSWR: %.2f\n", vswr));

        if (vswr < 1.5) {
            result.append("• Excellent matching\n");
        } else if (vswr < 2.0) {
            result.append("• Good matching\n");
        } else if (vswr < 3.0) {
            result.append("• Acceptable matching\n");
        } else {
            result.append("• Poor matching - consider redesign\n");
        }

        result.append("\nCommon Applications:\n");
        if (primaryImpedance > 1000 && secondaryImpedance < 100) {
            result.append("• Audio output transformer\n");
            result.append("• Tube amplifier to speaker matching\n");
        } else if (primaryImpedance < 100 && secondaryImpedance > 1000) {
            result.append("• Audio input transformer\n");
            result.append("• Microphone to amplifier matching\n");
        } else if (primaryImpedance == 50 || secondaryImpedance == 50) {
            result.append("• RF impedance matching\n");
            result.append("• Antenna coupling\n");
        } else {
            result.append("• General impedance transformation\n");
        }

        textResult.setText(result.toString());
    }

    private void clearAll() {
        // Clear all input fields
        editPrimaryTurns.setText("");
        editSecondaryTurns.setText("");
        editPrimaryVoltage.setText("");
        editTurnsRatio.setText("");
        editSecondaryCurrent.setText("");
        editInputPower.setText("");
        editOutputPower.setText("");
        editEfficiency.setText("");
        editPrimaryImpedance.setText("");
        editSecondaryImpedance.setText("");

        // Reset result text
        textResult.setText("Transformer calculation results will appear here");

        // Reset to first radio button
        radioGroupTransformerType.check(R.id.radio_turns_ratio);

        // Update visibility and formula
        updateVisibility();
        updateFormula();
    }





}