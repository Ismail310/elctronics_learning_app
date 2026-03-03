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

public class FrequencyActivity extends AppCompatActivity {

    private EditText editFrequency, editPeriod, editAngularFrequency;
    private Button btnCalculateFrequency, btnCalculatePeriod, btnCalculateAngular, btnClear;
    private TextView textResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_frequency);

        initViews();
        setupClickListeners();

    }

    private void initViews() {
        editFrequency = findViewById(R.id.edit_frequency);
        editPeriod = findViewById(R.id.edit_period);
        editAngularFrequency = findViewById(R.id.edit_angular_frequency);

        btnCalculateFrequency = findViewById(R.id.btn_calculate_frequency);
        btnCalculatePeriod = findViewById(R.id.btn_calculate_period);
        btnCalculateAngular = findViewById(R.id.btn_calculate_angular);
        btnClear = findViewById(R.id.btn_clear);

        textResult = findViewById(R.id.text_result);
    }

    private void setupClickListeners() {
        btnCalculateFrequency.setOnClickListener(v -> calculateFrequency());
        btnCalculatePeriod.setOnClickListener(v -> calculatePeriod());
        btnCalculateAngular.setOnClickListener(v -> calculateAngularFrequency());
        btnClear.setOnClickListener(v -> clearAll());
    }

    private void calculateFrequency() {
        String periodStr = editPeriod.getText().toString();

        if (TextUtils.isEmpty(periodStr)) {
            Toast.makeText(this, "Please enter period value", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double period = Double.parseDouble(periodStr);

            if (period <= 0) {
                Toast.makeText(this, "Period must be greater than zero", Toast.LENGTH_SHORT).show();
                return;
            }

            double frequency = 1.0 / period; // f = 1/T
            double angularFrequency = 2 * Math.PI * frequency; // ω = 2πf

            editFrequency.setText(String.format("%.6f", frequency));
            editAngularFrequency.setText(String.format("%.6f", angularFrequency));

            String result = String.format(
                    "Frequency: %.6f Hz\n" +
                            "Period: %.6f s\n" +
                            "Angular Frequency: %.6f rad/s\n" +
                            "Wavelength (in air): %.2f m",
                    frequency, period, angularFrequency,
                    299792458.0 / frequency // Speed of light / frequency
            );

            textResult.setText(result);

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid numbers", Toast.LENGTH_SHORT).show();
        }
    }

    private void calculatePeriod() {
        String frequencyStr = editFrequency.getText().toString();

        if (TextUtils.isEmpty(frequencyStr)) {
            Toast.makeText(this, "Please enter frequency value", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double frequency = Double.parseDouble(frequencyStr);

            if (frequency <= 0) {
                Toast.makeText(this, "Frequency must be greater than zero", Toast.LENGTH_SHORT).show();
                return;
            }

            double period = 1.0 / frequency; // T = 1/f
            double angularFrequency = 2 * Math.PI * frequency; // ω = 2πf

            editPeriod.setText(String.format("%.6f", period));
            editAngularFrequency.setText(String.format("%.6f", angularFrequency));

            String result = String.format(
                    "Frequency: %.6f Hz\n" +
                            "Period: %.6f s\n" +
                            "Angular Frequency: %.6f rad/s\n" +
                            "Wavelength (in air): %.2f m",
                    frequency, period, angularFrequency,
                    299792458.0 / frequency // Speed of light / frequency
            );

            textResult.setText(result);

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid numbers", Toast.LENGTH_SHORT).show();
        }
    }

    private void calculateAngularFrequency() {
        String frequencyStr = editFrequency.getText().toString();

        if (TextUtils.isEmpty(frequencyStr)) {
            Toast.makeText(this, "Please enter frequency value", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double frequency = Double.parseDouble(frequencyStr);

            if (frequency <= 0) {
                Toast.makeText(this, "Frequency must be greater than zero", Toast.LENGTH_SHORT).show();
                return;
            }

            double angularFrequency = 2 * Math.PI * frequency; // ω = 2πf
            double period = 1.0 / frequency; // T = 1/f

            editAngularFrequency.setText(String.format("%.6f", angularFrequency));
            editPeriod.setText(String.format("%.6f", period));

            String result = String.format(
                    "Frequency: %.6f Hz\n" +
                            "Period: %.6f s\n" +
                            "Angular Frequency: %.6f rad/s\n" +
                            "RPM: %.2f",
                    frequency, period, angularFrequency,
                    frequency * 60 // Convert Hz to RPM
            );

            textResult.setText(result);

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid numbers", Toast.LENGTH_SHORT).show();
        }
    }

    private void clearAll() {
        editFrequency.setText("");
        editPeriod.setText("");
        editAngularFrequency.setText("");
        textResult.setText("");
    }

}