package com.applov.electronica.Activities;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.applov.electronica.R;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

import java.util.ArrayList;
import java.util.List;

public class CurrentDividerActivity extends AppCompatActivity {

    private Spinner spinnerResistorCount;
    private EditText editTotalCurrent;
    private LinearLayout containerResistors;
    private Button btnCalculate, btnClear;
    private TextView textResult;

    private List<TextInputEditText> resistorInputs;
    private String[] resistorCounts = {"2", "3", "4", "5", "6"};


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_current_divider);

        initViews();
        setupSpinner();
        setupClickListeners();
        createResistorInputs(2); // Default 2 resistors
    }

    private void initViews() {
        spinnerResistorCount = findViewById(R.id.spinner_resistor_count);
        editTotalCurrent = findViewById(R.id.edit_total_current);
        containerResistors = findViewById(R.id.container_resistors);
        btnCalculate = findViewById(R.id.btn_calculate);
        btnClear = findViewById(R.id.btn_clear);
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
        btnCalculate.setOnClickListener(v -> calculateCurrentDivider());
        btnClear.setOnClickListener(v -> clearAll());
    }
    private void calculateCurrentDivider() {
        String totalCurrentStr = editTotalCurrent.getText().toString();

        if (TextUtils.isEmpty(totalCurrentStr)) {
            Toast.makeText(this, "Please enter total current", Toast.LENGTH_SHORT).show();
            return;
        }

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

            }catch (NumberFormatException e) {
                Toast.makeText(this, "Please enter valid numbers", Toast.LENGTH_SHORT).show();
                return;
            }
        }
        try {
            double totalCurrent = Double.parseDouble(totalCurrentStr);

            StringBuilder result = new StringBuilder();
            result.append("Current Divider Analysis:\n");
            result.append("Total Current: ").append(totalCurrent).append(" A\n\n");

            // Calculate equivalent parallel resistance
            double reciprocalSum = 0;
            for (double r : resistances) {
                reciprocalSum += 1.0 / r;
            }
            double equivalentResistance = 1.0 / reciprocalSum;

            result.append("Equivalent Parallel Resistance:\n");
            result.append(String.format("R_eq = %.4f Ω\n\n", equivalentResistance));

            // Calculate individual currents
            result.append("Individual Branch Currents:\n");
            double currentSum = 0;

            for (int i = 0; i < resistances.size(); i++) {
                double branchCurrent = totalCurrent * (equivalentResistance / resistances.get(i));
                currentSum += branchCurrent;

                result.append(String.format("I%d = %.4f A\n", i + 1, branchCurrent));
                result.append(String.format("   = I_total × (R_eq/R%d)\n", i + 1));
                result.append(String.format("   = %.4f × (%.4f/%.4f)\n",
                        totalCurrent, equivalentResistance, resistances.get(i)));
                result.append(String.format("   = %.4f A\n\n", branchCurrent));
            }

            // Verification
            result.append("Verification:\n");
            result.append(String.format("Sum of branch currents: %.4f A\n", currentSum));
            result.append(String.format("Total current: %.4f A\n", totalCurrent));
            result.append(String.format("Difference: %.6f A\n", Math.abs(totalCurrent - currentSum)));

            // Power calculations
            result.append("\nPower Distribution:\n");
            double totalPower = 0;
            for (int i = 0; i < resistances.size(); i++) {
                double branchCurrent = totalCurrent * (equivalentResistance / resistances.get(i));
                double power = branchCurrent * branchCurrent * resistances.get(i);
                totalPower += power;
                result.append(String.format("P%d = I%d² × R%d = %.4f W\n",
                        i + 1, i + 1, i + 1, power));
            }
            result.append(String.format("Total Power: %.4f W\n", totalPower));

            textResult.setText(result.toString());

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid numbers", Toast.LENGTH_SHORT).show();
        }
    }

    private void clearAll() {
        editTotalCurrent.setText("");
        for (TextInputEditText input : resistorInputs) {
            input.setText("");
        }
        textResult.setText("Current distribution results will appear here");
        spinnerResistorCount.setSelection(0);
    }

}