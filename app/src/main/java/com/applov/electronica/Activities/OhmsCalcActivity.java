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

public class OhmsCalcActivity extends AppCompatActivity {

    private EditText editVoltage, editCurrent, editResistance;
    private Button btnCalculateVoltage, btnCalculateCurrent, btnCalculateResistance, btnClear;
    private TextView textResult;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_ohms_calc);
        initViews();
        setupClickListeners();
    }

    private void initViews() {
        editVoltage = findViewById(R.id.edit_voltage);
        editCurrent = findViewById(R.id.edit_current);
        editResistance = findViewById(R.id.edit_resistance);

        btnCalculateVoltage = findViewById(R.id.btn_calculate_voltage);
        btnCalculateCurrent = findViewById(R.id.btn_calculate_current);
        btnCalculateResistance = findViewById(R.id.btn_calculate_resistance);
        btnClear = findViewById(R.id.btn_clear);

        textResult = findViewById(R.id.text_result);
    }

    private void setupClickListeners() {
        btnCalculateVoltage.setOnClickListener(v -> calculateVoltage());
        btnCalculateCurrent.setOnClickListener(v -> calculateCurrent());
        btnCalculateResistance.setOnClickListener(v -> calculateResistance());
        btnClear.setOnClickListener(v -> clearAll());
    }

    private void calculateVoltage() {
        String currentStr = editCurrent.getText().toString();
        String resistanceStr = editResistance.getText().toString();

        if (TextUtils.isEmpty(currentStr) || TextUtils.isEmpty(resistanceStr)) {
            Toast.makeText(this, "Please enter current and resistance values", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double current = Double.parseDouble(currentStr);
            double resistance = Double.parseDouble(resistanceStr);
            double voltage = current * resistance; // V = I * R

            editVoltage.setText(String.format("%.2f", voltage));
            textResult.setText(String.format("Voltage: %.2f V", voltage));
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid numbers", Toast.LENGTH_SHORT).show();
        }
    }

    private void calculateCurrent() {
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

            double current = voltage / resistance; // I = V / R

            editCurrent.setText(String.format("%.2f", current));
            textResult.setText(String.format("Current: %.2f A", current));
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid numbers", Toast.LENGTH_SHORT).show();
        }
    }

    private void calculateResistance() {
        String voltageStr = editVoltage.getText().toString();
        String currentStr = editCurrent.getText().toString();

        if (TextUtils.isEmpty(voltageStr) || TextUtils.isEmpty(currentStr)) {
            Toast.makeText(this, "Please enter voltage and current values", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double voltage = Double.parseDouble(voltageStr);
            double current = Double.parseDouble(currentStr);

            if (current == 0) {
                Toast.makeText(this, "Current cannot be zero", Toast.LENGTH_SHORT).show();
                return;
            }

            double resistance = voltage / current; // R = V / I

            editResistance.setText(String.format("%.2f", resistance));
            textResult.setText(String.format("Resistance: %.2f Ω", resistance));
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid numbers", Toast.LENGTH_SHORT).show();
        }
    }

    private void clearAll() {
        editVoltage.setText("");
        editCurrent.setText("");
        editResistance.setText("");
        textResult.setText("");
    }

}