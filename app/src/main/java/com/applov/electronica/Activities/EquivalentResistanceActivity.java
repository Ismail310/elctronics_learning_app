package com.applov.electronica.Activities;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.applov.electronica.R;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

import java.util.ArrayList;
import java.util.List;

public class EquivalentResistanceActivity extends AppCompatActivity {

    private RadioGroup radioGroupConnection;
    private Spinner spinnerResistorCount;
    private LinearLayout containerResistors;
    private CardView cardSimpleInput, cardMixedInput;
    private EditText editMixedR1, editMixedR2, editMixedR3, editMixedR4;
    private Button btnCalculate, btnClear;
    private TextView textFormula, textResult;

    private List<TextInputEditText> resistorInputs;
    private String[] resistorCounts = {"2", "3", "4", "5", "6", "7", "8"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_equivalent_resistance);

        initViews();
        setupSpinner();
        setupClickListeners();
        createResistorInputs(2); // Default 2 resistors
        updateFormula(R.id.radio_series);
    }

    private void initViews() {
        radioGroupConnection = findViewById(R.id.radio_group_connection);
        spinnerResistorCount = findViewById(R.id.spinner_resistor_count);
        containerResistors = findViewById(R.id.container_resistors);
        cardSimpleInput = findViewById(R.id.card_simple_input);
        cardMixedInput = findViewById(R.id.card_mixed_input);
        editMixedR1 = findViewById(R.id.edit_mixed_r1);
        editMixedR2 = findViewById(R.id.edit_mixed_r2);
        editMixedR3 = findViewById(R.id.edit_mixed_r3);
        editMixedR4 = findViewById(R.id.edit_mixed_r4);
        btnCalculate = findViewById(R.id.btn_calculate);
        btnClear = findViewById(R.id.btn_clear);
        textFormula = findViewById(R.id.text_formula);
        textResult = findViewById(R.id.text_result);

        resistorInputs = new ArrayList<>();
    }

    private void setupSpinner() {
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, resistorCounts);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerResistorCount.setAdapter(adapter);

        spinnerResistorCount.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                int count = Integer.parseInt(resistorCounts[position]);
                createResistorInputs(count);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
    }

    private void createResistorInputs(int count) {
        containerResistors.removeAllViews();
        resistorInputs.clear();

        for (int i = 0; i < count; i++) {
            TextInputLayout inputLayout = new TextInputLayout(this);
            inputLayout.setHint("R" + (i + 1) + " (Ω)");
            inputLayout.setEndIconMode(TextInputLayout.END_ICON_CLEAR_TEXT);

            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
            );
            layoutParams.setMargins(0, 0, 0, 32);
            inputLayout.setLayoutParams(layoutParams);

            TextInputEditText editText = new TextInputEditText(this);
            editText.setInputType(android.text.InputType.TYPE_CLASS_NUMBER |
                    android.text.InputType.TYPE_NUMBER_FLAG_DECIMAL);

            inputLayout.addView(editText);
            containerResistors.addView(inputLayout);
            resistorInputs.add(editText);
        }
    }

    private void setupClickListeners() {
        radioGroupConnection.setOnCheckedChangeListener((group, checkedId) -> {
            updateFormula(checkedId);
            updateInputVisibility(checkedId);
        });

        btnCalculate.setOnClickListener(v -> calculateEquivalentResistance());
        btnClear.setOnClickListener(v -> clearAll());
    }

    private void updateFormula(int checkedId) {
        String formula = "";
        if (checkedId == R.id.radio_series) {
            formula = "Series: R_total = R₁ + R₂ + R₃ + ...\n\n" +
                    "In series connection:\n" +
                    "• Same current flows through all resistors\n" +
                    "• Voltages add up\n" +
                    "• Total resistance increases";
        } else if (checkedId == R.id.radio_parallel) {
            formula = "Parallel: 1/R_total = 1/R₁ + 1/R₂ + 1/R₃ + ...\n\n" +
                    "For 2 resistors: R_total = (R₁ × R₂)/(R₁ + R₂)\n\n" +
                    "In parallel connection:\n" +
                    "• Same voltage across all resistors\n" +
                    "• Currents add up\n" +
                    "• Total resistance decreases";
        } else if (checkedId == R.id.radio_mixed) {
            formula = "Mixed Connection:\n" +
                    "Step 1: Calculate series combinations\n" +
                    "Step 2: Calculate parallel combinations\n" +
                    "Step 3: Add remaining series resistors\n\n" +
                    "Example: (R₁ + R₂) || R₃ + R₄";
        }
        textFormula.setText(formula);
    }

    private void updateInputVisibility(int checkedId) {
        if (checkedId == R.id.radio_mixed) {
            cardSimpleInput.setVisibility(View.GONE);
            cardMixedInput.setVisibility(View.VISIBLE);
        } else {
            cardSimpleInput.setVisibility(View.VISIBLE);
            cardMixedInput.setVisibility(View.GONE);
        }
    }

    private void calculateEquivalentResistance() {
        int selectedConnection = radioGroupConnection.getCheckedRadioButtonId();

        if (selectedConnection == R.id.radio_mixed) {
            calculateMixedConnection();
        } else {
            calculateSimpleConnection(selectedConnection);
        }
    }
    private void calculateSimpleConnection(int connectionType) {
        List<Double> resistances = new ArrayList<>();

        for (int i = 0; i < resistorInputs.size(); i++) {
            String resistanceStr = resistorInputs.get(i).getText().toString();
            if (TextUtils.isEmpty(resistanceStr)) {
                Toast.makeText(this, "Please enter R" + (i + 1), Toast.LENGTH_SHORT).show();
                return;
            }
            try {
                double resistance = Double.parseDouble(resistanceStr);
                if (resistance <= 0) {
                    Toast.makeText(this, "Resistance values must be positive", Toast.LENGTH_SHORT).show();
                    return;
                }
                resistances.add(resistance);
            } catch (NumberFormatException e) {
                Toast.makeText(this, "Please enter valid numbers", Toast.LENGTH_SHORT).show();
                return;
            }
        }

        StringBuilder result = new StringBuilder();
        double equivalentResistance;

        if (connectionType == R.id.radio_series) {
            result.append("Series Connection Analysis:\n\n");
            equivalentResistance = 0;

            result.append("Calculation:\n");
            result.append("R_total = ");
            for (int i = 0; i < resistances.size(); i++) {
                equivalentResistance += resistances.get(i);
                if (i == 0) {
                    result.append(String.format("%.2f", resistances.get(i)));
                } else {
                    result.append(String.format(" + %.2f", resistances.get(i)));
                }
            }
            result.append(String.format("\nR_total = %.4f Ω\n\n", equivalentResistance));

            // Additional analysis for series
            result.append("Series Connection Properties:\n");
            result.append("• Current is same through all resistors\n");
            result.append("• Voltage divides proportionally\n");
            result.append("• Power dissipated in each resistor:\n");

            double totalPower = 0;
            double current = 1.0; // Assume 1A for calculation
            for (int i = 0; i < resistances.size(); i++) {
                double power = current * current * resistances.get(i);
                totalPower += power;
                result.append(String.format("  P%d = I²R%d = %.4f W (at I=1A)\n",
                        i + 1, i + 1, power));
            }
            result.append(String.format("  Total Power = %.4f W (at I=1A)\n", totalPower));

        } else { // Parallel connection
            result.append("Parallel Connection Analysis:\n\n");

            result.append("Calculation:\n");
            result.append("1/R_total = ");
            double reciprocalSum = 0;

            for (int i = 0; i < resistances.size(); i++) {
                reciprocalSum += 1.0 / resistances.get(i);
                if (i == 0) {
                    result.append(String.format("1/%.2f", resistances.get(i)));
                } else {
                    result.append(String.format(" + 1/%.2f", resistances.get(i)));
                }
            }

            equivalentResistance = 1.0 / reciprocalSum;
            result.append(String.format("\n1/R_total = %.6f\n", reciprocalSum));
            result.append(String.format("R_total = %.4f Ω\n\n", equivalentResistance));

            // Additional analysis for parallel
            result.append("Parallel Connection Properties:\n");
            result.append("• Voltage is same across all resistors\n");
            result.append("• Current divides inversely with resistance\n");
            result.append("• Current distribution (at V=1V):\n");

            double totalCurrent = 0;
            for (int i = 0; i < resistances.size(); i++) {
                double current = 1.0 / resistances.get(i); // V=1V
                totalCurrent += current;
                result.append(String.format("  I%d = V/R%d = %.4f A\n",
                        i + 1, i + 1, current));
            }
            result.append(String.format("  Total Current = %.4f A\n", totalCurrent));
            result.append(String.format("  Verification: V/R_total = 1/%.4f = %.4f A ✓\n",
                    equivalentResistance, 1.0/equivalentResistance));
        }

        textResult.setText(result.toString());
    }
    private void calculateMixedConnection() {
        String r1Str = editMixedR1.getText().toString();
        String r2Str = editMixedR2.getText().toString();
        String r3Str = editMixedR3.getText().toString();
        String r4Str = editMixedR4.getText().toString();

        if (TextUtils.isEmpty(r1Str) || TextUtils.isEmpty(r2Str) || TextUtils.isEmpty(r3Str)) {
            Toast.makeText(this, "Please enter at least R1, R2, and R3", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double r1 = Double.parseDouble(r1Str);
            double r2 = Double.parseDouble(r2Str);
            double r3 = Double.parseDouble(r3Str);
            double r4 = TextUtils.isEmpty(r4Str) ? 0 : Double.parseDouble(r4Str);

            if (r1 <= 0 || r2 <= 0 || r3 <= 0 || (r4 <= 0 && !TextUtils.isEmpty(r4Str))) {
                Toast.makeText(this, "Resistance values must be positive", Toast.LENGTH_SHORT).show();
                return;
            }

            StringBuilder result = new StringBuilder();
            result.append("Mixed Connection Analysis:\n");
            result.append("Configuration: (R1 + R2) || R3");
            if (r4 > 0) {
                result.append(" + R4");
            }
            result.append("\n\n");

            // Step 1: Calculate R1 + R2 (series)
            double r12_series = r1 + r2;
            result.append("Step 1 - Series combination:\n");
            result.append(String.format("R12 = R1 + R2 = %.2f + %.2f = %.4f Ω\n\n", r1, r2, r12_series));

            // Step 2: Calculate R12 || R3 (parallel)
            double r123_parallel = (r12_series * r3) / (r12_series + r3);
            result.append("Step 2 - Parallel combination:\n");
            result.append(String.format("R123 = R12 || R3 = (R12 × R3)/(R12 + R3)\n"));
            result.append(String.format("R123 = (%.4f × %.2f)/(%.4f + %.2f)\n", r12_series, r3, r12_series, r3));
            result.append(String.format("R123 = %.4f Ω\n\n", r123_parallel));

            // Step 3: Add R4 if present
            double totalResistance = r123_parallel;
            if (r4 > 0) {
                totalResistance += r4;
                result.append("Step 3 - Add series resistor:\n");
                result.append(String.format("R_total = R123 + R4 = %.4f + %.2f = %.4f Ω\n\n",
                        r123_parallel, r4, totalResistance));
            }

            result.append(String.format("Final Equivalent Resistance: %.4f Ω\n\n", totalResistance));

            // Circuit analysis
            result.append("Circuit Analysis (at V_total = 10V):\n");
            double totalCurrent = 10.0 / totalResistance;
            result.append(String.format("Total Current: I_total = %.4f A\n\n", totalCurrent));

            // Current through R4 (if present)
            double currentThroughR123 = totalCurrent;
            if (r4 > 0) {
                result.append(String.format("Current through R4: %.4f A\n", totalCurrent));
                result.append(String.format("Voltage across R4: %.4f V\n", totalCurrent * r4));
                result.append(String.format("Voltage across R123: %.4f V\n\n", totalCurrent * r123_parallel));
            }

            // Current distribution in parallel section
            double voltageAcrossParallel = currentThroughR123 * r123_parallel;
            double currentThroughR12 = voltageAcrossParallel / r12_series;
            double currentThroughR3 = voltageAcrossParallel / r3;

            result.append("Current Distribution:\n");
            result.append(String.format("Current through R1 & R2: %.4f A\n", currentThroughR12));
            result.append(String.format("Current through R3: %.4f A\n", currentThroughR3));
            result.append(String.format("Verification: %.4f + %.4f = %.4f A ✓\n\n",
                    currentThroughR12, currentThroughR3, currentThroughR123));

            // Voltage distribution
            result.append("Voltage Distribution:\n");
            result.append(String.format("Voltage across R1: %.4f V\n", currentThroughR12 * r1));
            result.append(String.format("Voltage across R2: %.4f V\n", currentThroughR12 * r2));
            result.append(String.format("Voltage across R3: %.4f V\n", currentThroughR3 * r3));

            // Power calculations
            result.append("\nPower Distribution:\n");
            result.append(String.format("Power in R1: %.4f W\n", currentThroughR12 * currentThroughR12 * r1));
            result.append(String.format("Power in R2: %.4f W\n", currentThroughR12 * currentThroughR12 * r2));
            result.append(String.format("Power in R3: %.4f W\n", currentThroughR3 * currentThroughR3 * r3));
            if (r4 > 0) {
                result.append(String.format("Power in R4: %.4f W\n", totalCurrent * totalCurrent * r4));
            }

            textResult.setText(result.toString());

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid numbers", Toast.LENGTH_SHORT).show();
        }
    }

    private void clearAll() {
        for (TextInputEditText input : resistorInputs) {
            input.setText("");
        }
        editMixedR1.setText("");
        editMixedR2.setText("");
        editMixedR3.setText("");
        editMixedR4.setText("");
        textResult.setText("Equivalent resistance will appear here");
        spinnerResistorCount.setSelection(0);
        radioGroupConnection.check(R.id.radio_series);
        updateFormula(R.id.radio_series);
        updateInputVisibility(R.id.radio_series);
    }

}