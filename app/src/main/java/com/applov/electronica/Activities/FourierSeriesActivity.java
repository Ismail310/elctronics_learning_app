package com.applov.electronica.Activities;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.applov.electronica.R;

public class FourierSeriesActivity extends AppCompatActivity {

    private RadioGroup radioGroupForm;
    private Spinner spinnerFunctionType;
    private EditText editPeriod, editAmplitude, editHarmonics;
    private Button btnCalculate, btnClear;
    private TextView textFormula, textResult;

    private String[] functionTypes = {
            "Square Wave",
            "Sawtooth Wave",
            "Triangle Wave",
            "Half-wave Rectified Sine",
            "Full-wave Rectified Sine"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_fourier_series);

        initViews();
        setupSpinner();
        setupClickListeners();
    }

    private void initViews() {
        radioGroupForm = findViewById(R.id.radio_group_form);
        spinnerFunctionType = findViewById(R.id.spinner_function_type);
        editPeriod = findViewById(R.id.edit_period);
        editAmplitude = findViewById(R.id.edit_amplitude);
        editHarmonics = findViewById(R.id.edit_harmonics);
        btnCalculate = findViewById(R.id.btn_calculate);
        btnClear = findViewById(R.id.btn_clear);
        textFormula = findViewById(R.id.text_formula);
        textResult = findViewById(R.id.text_result);
    }

    private void setupSpinner() {
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, functionTypes);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerFunctionType.setAdapter(adapter);
    }

    private void setupClickListeners() {
        radioGroupForm.setOnCheckedChangeListener((group, checkedId) -> {
            updateFormula(checkedId);
        });

        btnCalculate.setOnClickListener(v -> calculateFourierSeries());
        btnClear.setOnClickListener(v -> clearAll());
    }

    private void updateFormula(int checkedId) {
        String formula = "";
        if (checkedId == R.id.radio_trigonometric) {
            formula = "f(t) = a₀ + Σ[aₙcos(nωt) + bₙsin(nωt)]\n\n" +
                    "a₀ = (1/T)∫f(t)dt\n" +
                    "aₙ = (2/T)∫f(t)cos(nωt)dt\n" +
                    "bₙ = (2/T)∫f(t)sin(nωt)dt";
        } else if (checkedId == R.id.radio_exponential) {
            formula = "f(t) = Σ cₙe^(jnωt)\n\n" +
                    "cₙ = (1/T)∫f(t)e^(-jnωt)dt\n" +
                    "c₋ₙ = c̄ₙ (complex conjugate)";
        } else if (checkedId == R.id.radio_compact) {
            formula = "f(t) = a₀ + Σ Aₙcos(nωt + φₙ)\n\n" +
                    "Aₙ = √(aₙ² + bₙ²)\n" +
                    "φₙ = -arctan(bₙ/aₙ)";
        }
        textFormula.setText(formula);
    }

    private void calculateFourierSeries() {
        String periodStr = editPeriod.getText().toString();
        String amplitudeStr = editAmplitude.getText().toString();
        String harmonicsStr = editHarmonics.getText().toString();

        if (TextUtils.isEmpty(periodStr) || TextUtils.isEmpty(amplitudeStr) || TextUtils.isEmpty(harmonicsStr)) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double period = Double.parseDouble(periodStr);
            double amplitude = Double.parseDouble(amplitudeStr);
            int harmonics = Integer.parseInt(harmonicsStr);

            String functionType = spinnerFunctionType.getSelectedItem().toString();
            int selectedForm = radioGroupForm.getCheckedRadioButtonId();

            StringBuilder result = new StringBuilder();
            result.append("Fourier Series for ").append(functionType).append(":\n");
            result.append("Period T = ").append(period).append(" s\n");
            result.append("Amplitude A = ").append(amplitude).append("\n");
            result.append("ω = ").append(String.format("%.4f", 2 * Math.PI / period)).append(" rad/s\n\n");

            if (selectedForm == R.id.radio_trigonometric) {
                calculateTrigonometric(result, functionType, amplitude, period, harmonics);
            } else if (selectedForm == R.id.radio_exponential) {
                calculateExponential(result, functionType, amplitude, period, harmonics);
            } else if (selectedForm == R.id.radio_compact) {
                calculateCompact(result, functionType, amplitude, period, harmonics);
            }

            textResult.setText(result.toString());

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid numbers", Toast.LENGTH_SHORT).show();
        }
    }

    private void calculateTrigonometric(StringBuilder result, String functionType,
                                        double amplitude, double period, int harmonics) {
        double omega = 2 * Math.PI / period;

        result.append("Trigonometric Form:\n");

        switch (functionType) {
            case "Square Wave":
                result.append("a₀ = 0\n");
                result.append("aₙ = 0 (for all n)\n");
                for (int n = 1; n <= harmonics; n += 2) {
                    double bn = (4 * amplitude) / (Math.PI * n);
                    result.append(String.format("b%d = %.4f\n", n, bn));
                }
                result.append("\nSeries: f(t) = ");
                for (int n = 1; n <= harmonics; n += 2) {
                    double bn = (4 * amplitude) / (Math.PI * n);
                    if (n == 1) {
                        result.append(String.format("%.4f·sin(%.4f·t)", bn, n * omega));
                    } else {
                        result.append(String.format(" + %.4f·sin(%.4f·t)", bn, n * omega));
                    }
                }
                break;

            case "Sawtooth Wave":
                result.append("a₀ = 0\n");
                result.append("aₙ = 0 (for all n)\n");
                for (int n = 1; n <= harmonics; n++) {
                    double bn = (2 * amplitude * Math.pow(-1, n + 1)) / (Math.PI * n);
                    result.append(String.format("b%d = %.4f\n", n, bn));
                }
                break;

            case "Triangle Wave":
                result.append("a₀ = 0\n");
                result.append("aₙ = 0 (for even n)\n");
                for (int n = 1; n <= harmonics; n += 2) {
                    double an = (8 * amplitude * Math.pow(-1, (n - 1) / 2)) / (Math.PI * Math.PI * n * n);
                    result.append(String.format("a%d = %.4f\n", n, an));
                }
                break;
        }
    }

    private void calculateExponential(StringBuilder result, String functionType,
                                      double amplitude, double period, int harmonics) {
        result.append("Exponential Form:\n");
        result.append("f(t) = Σ cₙe^(jnωt)\n\n");

        // For square wave example
        if (functionType.equals("Square Wave")) {
            result.append("c₀ = 0\n");
            for (int n = 1; n <= harmonics; n++) {
                if (n % 2 == 1) { // odd harmonics only
                    double cn_real = 0;
                    double cn_imag = (2 * amplitude) / (Math.PI * n);
                    result.append(String.format("c%d = %.4fj\n", n, cn_imag));
                    result.append(String.format("c%d = %.4fj\n", -n, -cn_imag));
                }
            }
        }
    }

    private void calculateCompact(StringBuilder result, String functionType,
                                  double amplitude, double period, int harmonics) {
        result.append("Compact Form:\n");
        result.append("f(t) = a₀ + Σ Aₙcos(nωt + φₙ)\n\n");

        // For square wave example
        if (functionType.equals("Square Wave")) {
            result.append("a₀ = 0\n");
            for (int n = 1; n <= harmonics; n += 2) {
                double An = (4 * amplitude) / (Math.PI * n);
                double phi_n = -Math.PI / 2; // -90 degrees for sine to cosine conversion
                result.append(String.format("A%d = %.4f, φ%d = %.2f° (%.4f rad)\n",
                        n, An, n, Math.toDegrees(phi_n), phi_n));
            }
        }
    }

    private void clearAll() {
        editPeriod.setText("");
        editAmplitude.setText("");
        editHarmonics.setText("5");
        textResult.setText("Results will appear here");
        spinnerFunctionType.setSelection(0);
        radioGroupForm.check(R.id.radio_trigonometric);
        updateFormula(R.id.radio_trigonometric);
    }

}