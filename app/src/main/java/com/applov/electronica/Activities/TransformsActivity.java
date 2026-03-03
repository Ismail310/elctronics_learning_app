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

public class TransformsActivity extends AppCompatActivity {

    private RadioGroup radioGroupTransform;
    private Spinner spinnerFunction;
    private EditText editParamA, editParamB, editVariable;
    private Button btnCalculate, btnClear;
    private TextView textFormula, textResult;

    private String[] functions = {
            "Unit Step u(t)",
            "Exponential e^(-at)",
            "Sine sin(ωt)",
            "Cosine cos(ωt)",
            "Ramp t·u(t)",
            "Impulse δ(t)",
            "Exponential Sine e^(-at)sin(ωt)",
            "Exponential Cosine e^(-at)cos(ωt)"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_transforms);

        initViews();
        setupSpinner();
        setupClickListeners();
        updateFormula(R.id.radio_fourier);
    }

    private void initViews() {
        radioGroupTransform = findViewById(R.id.radio_group_transform);
        spinnerFunction = findViewById(R.id.spinner_function);
        editParamA = findViewById(R.id.edit_param_a);
        editParamB = findViewById(R.id.edit_param_b);
        editVariable = findViewById(R.id.edit_variable);
        btnCalculate = findViewById(R.id.btn_calculate);
        btnClear = findViewById(R.id.btn_clear);
        textFormula = findViewById(R.id.text_formula);
        textResult = findViewById(R.id.text_result);
    }

    private void setupSpinner() {
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, functions);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerFunction.setAdapter(adapter);
    }

    private void setupClickListeners() {
        radioGroupTransform.setOnCheckedChangeListener((group, checkedId) -> {
            updateFormula(checkedId);
        });

        btnCalculate.setOnClickListener(v -> calculateTransform());
        btnClear.setOnClickListener(v -> clearAll());
    }
    private void updateFormula(int checkedId) {
        String formula = "";
        if (checkedId == R.id.radio_fourier) {
            formula = "F(ω) = ∫_{-∞}^{∞} f(t)e^{-jωt} dt\n\n" +
                    "Fourier Transform Properties:\n" +
                    "• Linearity: F{af(t) + bg(t)} = aF(ω) + bG(ω)\n" +
                    "• Time Shifting: F{f(t-a)} = e^{-jωa}F(ω)\n" +
                    "• Frequency Shifting: F{e^{jω₀t}f(t)} = F(ω-ω₀)\n" +
                    "• Scaling: F{f(at)} = (1/|a|)F(ω/a)";
        } else if (checkedId == R.id.radio_laplace) {
            formula = "F(s) = ∫_{0}^{∞} f(t)e^{-st} dt\n\n" +
                    "Laplace Transform Properties:\n" +
                    "• Linearity: L{af(t) + bg(t)} = aF(s) + bG(s)\n" +
                    "• Time Shifting: L{f(t-a)u(t-a)} = e^{-as}F(s)\n" +
                    "• Frequency Shifting: L{e^{at}f(t)} = F(s-a)\n" +
                    "• Differentiation: L{f'(t)} = sF(s) - f(0)\n" +
                    "• Integration: L{∫f(t)dt} = F(s)/s";
        }else if (checkedId == R.id.radio_z_transform) {
            formula = "F(z) = Σ_{n=0}^{∞} f[n]z^{-n}\n\n" +
                    "Z-Transform Properties:\n" +
                    "• Linearity: Z{af[n] + bg[n]} = aF(z) + bG(z)\n" +
                    "• Time Shifting: Z{f[n-k]} = z^{-k}F(z)\n" +
                    "• Scaling: Z{a^n f[n]} = F(z/a)\n" +
                    "• Convolution: Z{f[n]*g[n]} = F(z)G(z)";
        }
        textFormula.setText(formula);
    }

    private void calculateTransform() {
        String paramAStr = editParamA.getText().toString();
        String paramBStr = editParamB.getText().toString();
        String variableStr = editVariable.getText().toString();

        if (TextUtils.isEmpty(variableStr)) {
            Toast.makeText(this, "Please enter variable value", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double paramA = TextUtils.isEmpty(paramAStr) ? 1.0 : Double.parseDouble(paramAStr);
            double paramB = TextUtils.isEmpty(paramBStr) ? 1.0 : Double.parseDouble(paramBStr);
            double variable = Double.parseDouble(variableStr);

            String functionType = spinnerFunction.getSelectedItem().toString();
            int selectedTransform = radioGroupTransform.getCheckedRadioButtonId();

            StringBuilder result = new StringBuilder();
            result.append("Transform of ").append(functionType).append(":\n");
            result.append("Parameter A = ").append(paramA).append("\n");
            result.append("Parameter B = ").append(paramB).append("\n");

            if (selectedTransform == R.id.radio_fourier) {
                result.append("Variable ω = ").append(variable).append(" rad/s\n\n");
                calculateFourierTransform(result, functionType, paramA, paramB, variable);
            } else if (selectedTransform == R.id.radio_laplace) {
                result.append("Variable s = ").append(variable).append("\n\n");
                calculateLaplaceTransform(result, functionType, paramA, paramB, variable);
            } else if (selectedTransform == R.id.radio_z_transform) {
                result.append("Variable z = ").append(variable).append("\n\n");
                calculateZTransform(result, functionType, paramA, paramB, variable);
            }

            textResult.setText(result.toString());

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid numbers", Toast.LENGTH_SHORT).show();
        }
    }

    private void calculateFourierTransform(StringBuilder result, String functionType,
                                           double paramA, double paramB, double omega) {
        result.append("Fourier Transform Result:\n");

        switch (functionType) {
            case "Unit Step u(t)":
                result.append("F(ω) = πδ(ω) + 1/(jω)\n");
                result.append("At ω = ").append(omega).append(":\n");
                if (omega == 0) {
                    result.append("F(0) = undefined (impulse at origin)\n");
                } else {
                    double imagPart = -1.0 / omega;
                    result.append(String.format("F(%.3f) = %.4fj\n", omega, imagPart));
                }
                break;

            case "Exponential e^(-at)":
                result.append("F(ω) = 1/(a + jω)\n");
                result.append("At ω = ").append(omega).append(":\n");
                double magnitude = 1.0 / Math.sqrt(paramA * paramA + omega * omega);
                double phase = -Math.atan2(omega, paramA);
                result.append(String.format("Magnitude: %.4f\n", magnitude));
                result.append(String.format("Phase: %.4f rad (%.2f°)\n", phase, Math.toDegrees(phase)));
                break;

            case "Sine sin(ωt)":
                result.append("F(ω) = jπ[δ(ω+ω₀) - δ(ω-ω₀)]\n");
                result.append("For sin(").append(paramA).append("t):\n");
                result.append("Non-zero only at ω = ±").append(paramA).append("\n");
                break;

            case "Cosine cos(ωt)":
                result.append("F(ω) = π[δ(ω+ω₀) + δ(ω-ω₀)]\n");
                result.append("For cos(").append(paramA).append("t):\n");
                result.append("Non-zero only at ω = ±").append(paramA).append("\n");
                break;
        }
    }

    private void calculateLaplaceTransform(StringBuilder result, String functionType,
                                           double paramA, double paramB, double s) {
        result.append("Laplace Transform Result:\n");

        switch (functionType) {
            case "Unit Step u(t)":
                result.append("F(s) = 1/s\n");
                result.append("At s = ").append(s).append(":\n");
                if (s == 0) {
                    result.append("F(0) = undefined\n");
                } else {
                    result.append(String.format("F(%.3f) = %.4f\n", s, 1.0/s));
                }
                break;

            case "Exponential e^(-at)":
                result.append("F(s) = 1/(s + a)\n");
                result.append("At s = ").append(s).append(":\n");
                result.append(String.format("F(%.3f) = %.4f\n", s, 1.0/(s + paramA)));
                break;

            case "Sine sin(ωt)":
                result.append("F(s) = ω/(s² + ω²)\n");
                result.append("For sin(").append(paramA).append("t):\n");
                double denominator = s * s + paramA * paramA;
                result.append(String.format("F(%.3f) = %.4f\n", s, paramA/denominator));
                break;

            case "Cosine cos(ωt)":
                result.append("F(s) = s/(s² + ω²)\n");
                result.append("For cos(").append(paramA).append("t):\n");
                double denom = s * s + paramA * paramA;
                result.append(String.format("F(%.3f) = %.4f\n", s, s/denom));
                break;

            case "Ramp t·u(t)":
                result.append("F(s) = 1/s²\n");
                result.append("At s = ").append(s).append(":\n");
                if (s == 0) {
                    result.append("F(0) = undefined\n");
                } else {
                    result.append(String.format("F(%.3f) = %.4f\n", s, 1.0/(s*s)));
                }
                break;
        }
    }

    private void calculateZTransform(StringBuilder result, String functionType,
                                     double paramA, double paramB, double z) {
        result.append("Z-Transform Result:\n");

        switch (functionType) {
            case "Unit Step u(t)":
                result.append("F(z) = z/(z-1)\n");
                result.append("At z = ").append(z).append(":\n");
                if (z == 1) {
                    result.append("F(1) = undefined\n");
                } else {
                    result.append(String.format("F(%.3f) = %.4f\n", z, z/(z-1)));
                }
                break;

            case "Exponential e^(-at)":
                result.append("F(z) = z/(z - e^(-aT))\n");
                result.append("For sampling period T = 1:\n");
                double expVal = Math.exp(-paramA);
                result.append(String.format("F(z) = z/(z - %.4f)\n", expVal));
                result.append("At z = ").append(z).append(":\n");
                if (Math.abs(z - expVal) < 1e-10) {
                    result.append("F(z) = undefined (pole)\n");
                } else {
                    result.append(String.format("F(%.3f) = %.4f\n", z, z/(z - expVal)));
                }
                break;

            case "Ramp t·u(t)":
                result.append("F(z) = Tz/(z-1)²\n");
                result.append("For T = 1:\n");
                result.append("F(z) = z/(z-1)²\n");
                result.append("At z = ").append(z).append(":\n");
                if (z == 1) {
                    result.append("F(1) = undefined\n");
                } else {
                    double denominator = (z - 1) * (z - 1);
                    result.append(String.format("F(%.3f) = %.4f\n", z, z/denominator));
                }
                break;
        }
    }

    private void clearAll() {
        editParamA.setText("");
        editParamB.setText("");
        editVariable.setText("");
        textResult.setText("Transform results will appear here");
        spinnerFunction.setSelection(0);
        radioGroupTransform.check(R.id.radio_fourier);
        updateFormula(R.id.radio_fourier);
    }
}