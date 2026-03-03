package com.applov.electronica.Activities;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.applov.electronica.R;

public class PowerCalcActivity extends AppCompatActivity {

    private EditText editVoltage, editCurrent, editResistance, editPower;
    private Button btnCalculatePowerVI, btnCalculatePowerVR, btnCalculatePowerIR, btnClear;
    private TextView textResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_power_calc);

        initViews();
        setupClickListeners();
    }

    private void initViews() {
        editVoltage = findViewById(R.id.edit_voltage);
        editCurrent = findViewById(R.id.edit_current);
        editResistance = findViewById(R.id.edit_resistance);
        editPower = findViewById(R.id.edit_power);

        btnCalculatePowerVI = findViewById(R.id.btn_calculate_power_vi);
        btnCalculatePowerVR = findViewById(R.id.btn_calculate_power_vr);
        btnCalculatePowerIR = findViewById(R.id.btn_calculate_power_ir);
        btnClear = findViewById(R.id.btn_clear);

        textResult = findViewById(R.id.text_result);
    }

    private void setupClickListeners() {
        btnCalculatePowerVI.setOnClickListener(v -> calculatePowerVI());
        btnCalculatePowerVR.setOnClickListener(v -> calculatePowerVR());
        btnCalculatePowerIR.setOnClickListener(v -> calculatePowerIR());
        btnClear.setOnClickListener(v -> clearAll());
    }

    private void calculatePowerVI() {
        String voltageStr = editVoltage.getText().toString();
        String currentStr = editCurrent.getText().toString();

        if (TextUtils.isEmpty(voltageStr) || TextUtils.isEmpty(currentStr)) {
            Toast.makeText(this, "Please enter voltage and current values", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double voltage = Double.parseDouble(voltageStr);
            double current = Double.parseDouble(currentStr);

            double power = voltage * current; // P = V × I
            double resistance = voltage / current; // R = V / I

            editPower.setText(String.format("%.3f", power));
            editResistance.setText(String.format("%.3f", resistance));

            String result = String.format(
                    "Power: %.3f W\n" +
                            "Resistance: %.3f Ω\n" +
                            "Energy per hour: %.3f Wh\n" +
                            "Cost per hour (at $0.12/kWh): $%.4f",
                    power, resistance,
                    power, // Wh = W × 1h
                    (power / 1000) * 0.12 // Cost calculation
            );

            textResult.setText(result);

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid numbers", Toast.LENGTH_SHORT).show();
        }
    }

    private void calculatePowerVR() {
        String voltageStr = editVoltage.getText().toString();
        String resistanceStr = editResistance.getText().toString();

        if (TextUtils.isEmpty(voltageStr) || TextUtils.isEmpty(resistanceStr)) {
            Toast.makeText(this, "Please enter voltage and resistance values", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double voltage = Double.parseDouble(voltageStr);
            double resistance = Double.parseDouble(resistanceStr);

            if (resistance == 0) {
                Toast.makeText(this, "Resistance cannot be zero", Toast.LENGTH_SHORT).show();
                return;
            }

            double power = (voltage * voltage) / resistance; // P = V² / R
            double current = voltage / resistance; // I = V / R

            editPower.setText(String.format("%.3f", power));
            editCurrent.setText(String.format("%.3f", current));

            String result = String.format(
                    "Power: %.3f W\n" +
                            "Current: %.3f A\n" +
                            "Energy per hour: %.3f Wh\n" +
                            "Heat dissipated: %.3f BTU/h",
                    power, current,
                    power, // Wh = W × 1h
                    power * 3.412 // Convert watts to BTU/h
            );

            textResult.setText(result);

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid numbers", Toast.LENGTH_SHORT).show();
        }

    }

    private void calculatePowerIR() {
        String currentStr = editCurrent.getText().toString();
        String resistanceStr = editResistance.getText().toString();

        if (TextUtils.isEmpty(currentStr) || TextUtils.isEmpty(resistanceStr)) {
            Toast.makeText(this, "Please enter current and resistance values", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double current = Double.parseDouble(currentStr);
            double resistance = Double.parseDouble(resistanceStr);

            double power = current * current * resistance; // P = I² × R
            double voltage = current * resistance; // V = I × R

            editPower.setText(String.format("%.3f", power));
            editVoltage.setText(String.format("%.3f", voltage));

            String result = String.format(
                    "Power: %.3f W\n" +
                            "Voltage: %.3f V\n" +
                            "Energy per hour: %.3f Wh\n" +
                            "Current density: %.3f A/mm²",
                    power, voltage,
                    power, // Wh = W × 1h
                    current / 1.0 // Assuming 1mm² wire cross-section
            );

            textResult.setText(result);

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid numbers", Toast.LENGTH_SHORT).show();
        }
    }

    private void clearAll() {
        editVoltage.setText("");
        editCurrent.setText("");
        editResistance.setText("");
        editPower.setText("");
        textResult.setText("");
    }


}