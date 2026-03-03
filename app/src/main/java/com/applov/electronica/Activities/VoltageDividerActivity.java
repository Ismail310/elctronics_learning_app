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

public class VoltageDividerActivity extends AppCompatActivity {

    private EditText editInputVoltage, editR1, editR2;
    private Button btnCalculate, btnClear;
    private TextView textResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_voltage_divider);

        initViews();
        setupClickListeners();

    }

    private void initViews() {
        editInputVoltage = findViewById(R.id.edit_input_voltage);
        editR1 = findViewById(R.id.edit_r1);
        editR2 = findViewById(R.id.edit_r2);

        btnCalculate = findViewById(R.id.btn_calculate);
        btnClear = findViewById(R.id.btn_clear);

        textResult = findViewById(R.id.text_result);
    }

    private void setupClickListeners() {
        btnCalculate.setOnClickListener(v -> calculateVoltageDivider());
        btnClear.setOnClickListener(v -> clearAll());
    }

    private void calculateVoltageDivider() {
        String inputVoltageStr = editInputVoltage.getText().toString();
        String r1Str = editR1.getText().toString();
        String r2Str = editR2.getText().toString();

        if (TextUtils.isEmpty(inputVoltageStr) || TextUtils.isEmpty(r1Str) || TextUtils.isEmpty(r2Str)) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double inputVoltage = Double.parseDouble(inputVoltageStr);
            double r1 = Double.parseDouble(r1Str);
            double r2 = Double.parseDouble(r2Str);

            if (r1 == 0 || r2 == 0) {
                Toast.makeText(this, "Resistance values cannot be zero", Toast.LENGTH_SHORT).show();
                return;
            }

            // Calculate output voltage: Vout = Vin * (R2 / (R1 + R2))
            double outputVoltage = inputVoltage * (r2 / (r1 + r2));

            // Calculate total resistance
            double totalResistance = r1 + r2;

            // Calculate current through the divider
            double current = inputVoltage / totalResistance;

            // Calculate power dissipated in each resistor
            double powerR1 = Math.pow(current, 2) * r1;
            double powerR2 = Math.pow(current, 2) * r2;
            double totalPower = powerR1 + powerR2;

            String result = String.format(
                    "Output Voltage: %.2f V\n" +
                            "Voltage Ratio: %.2f%%\n" +
                            "Total Resistance: %.2f Ω\n" +
                            "Current: %.2f mA\n" +
                            "Power R1: %.2f mW\n" +
                            "Power R2: %.2f mW\n" +
                            "Total Power: %.2f mW",
                    outputVoltage,
                    (outputVoltage / inputVoltage) * 100,
                    totalResistance,
                    current * 1000, // Convert to mA
                    powerR1 * 1000, // Convert to mW
                    powerR2 * 1000, // Convert to mW
                    totalPower * 1000 // Convert to mW
            );

            textResult.setText(result);

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid numbers", Toast.LENGTH_SHORT).show();
        }
    }

    private void clearAll() {
        editInputVoltage.setText("");
        editR1.setText("");
        editR2.setText("");
        textResult.setText("");
    }

}