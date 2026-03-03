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

public class ResistorsCalcActivity extends AppCompatActivity {

    private EditText editSupplyVoltage, editLedVoltage, editLedCurrent;
    private Button btnCalculate, btnClear;
    private TextView textResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_resistors_calc);
        initViews();
        setupClickListeners();
    }

    private void initViews() {
        editSupplyVoltage = findViewById(R.id.edit_supply_voltage);
        editLedVoltage = findViewById(R.id.edit_led_voltage);
        editLedCurrent = findViewById(R.id.edit_led_current);

        btnCalculate = findViewById(R.id.btn_calculate);
        btnClear = findViewById(R.id.btn_clear);

        textResult = findViewById(R.id.text_result);
    }

    private void setupClickListeners() {
        btnCalculate.setOnClickListener(v -> calculateResistor());
        btnClear.setOnClickListener(v -> clearAll());
    }

    private void calculateResistor() {
        String supplyVoltageStr = editSupplyVoltage.getText().toString();
        String ledVoltageStr = editLedVoltage.getText().toString();
        String ledCurrentStr = editLedCurrent.getText().toString();

        if (TextUtils.isEmpty(supplyVoltageStr) || TextUtils.isEmpty(ledVoltageStr) || TextUtils.isEmpty(ledCurrentStr)) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double supplyVoltage = Double.parseDouble(supplyVoltageStr);
            double ledVoltage = Double.parseDouble(ledVoltageStr);
            double ledCurrent = Double.parseDouble(ledCurrentStr) / 1000; // Convert mA to A

            if (ledCurrent == 0) {
                Toast.makeText(this, "LED current cannot be zero", Toast.LENGTH_SHORT).show();
                return;
            }

            if (supplyVoltage <= ledVoltage) {
                Toast.makeText(this, "Supply voltage must be greater than LED voltage", Toast.LENGTH_SHORT).show();
                return;
            }

            double resistorValue = (supplyVoltage - ledVoltage) / ledCurrent;
            double power = Math.pow(supplyVoltage - ledVoltage, 2) / resistorValue;

            textResult.setText(String.format(
                    "Resistor Value: %.2f Ω\nPower Rating: %.2f W\nRecommended: %.2f W resistor",
                    resistorValue, power, getRecommendedPowerRating(power)
            ));

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid numbers", Toast.LENGTH_SHORT).show();
        }
    }

    private double getRecommendedPowerRating(double calculatedPower) {
        double[] standardRatings = {0.125, 0.25, 0.5, 1.0, 2.0, 5.0};
        for (double rating : standardRatings) {
            if (calculatedPower * 2 <= rating) { // 2x safety factor
                return rating;
            }
        }
        return 5.0; // Default to 5W if higher
    }

    private void clearAll() {
        editSupplyVoltage.setText("");
        editLedVoltage.setText("");
        editLedCurrent.setText("");
        textResult.setText("");
    }

}