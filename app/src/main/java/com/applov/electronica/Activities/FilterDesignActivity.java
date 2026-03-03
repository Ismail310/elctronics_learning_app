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

public class FilterDesignActivity extends AppCompatActivity {


    private RadioGroup radioGroupFilterType, radioGroupImplementation, radioGroupResponse;
    private Spinner spinnerOrder;
    private EditText editCutoffFreq, editBandwidth, editRipple, editCapacitor, editResistor;
    private LinearLayout containerBandpass, containerRipple, containerComponents;
    private CardView cardActiveComponents, cardPassiveComponents;
    private Button btnCalculate, btnClear;
    private TextView textFormula, textResult;

    private String[] filterOrders = {"1", "2", "3", "4", "5", "6", "7", "8"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_filter_design);

        spinnerOrder = findViewById(R.id.spinner_order);

        initViews();
        setupSpinners();
        setupClickListeners();
        updateFormula();
    }

    private void initViews() {
        radioGroupFilterType = findViewById(R.id.radio_group_filter_type);
        radioGroupImplementation = findViewById(R.id.radio_group_filter_implementation);
        radioGroupResponse = findViewById(R.id.radio_group_response); // ADD THIS LINE

        btnCalculate = findViewById(R.id.btn_calculate);
        btnClear = findViewById(R.id.btn_clear);
        textFormula = findViewById(R.id.text_formula);
        textResult = findViewById(R.id.text_result);

        containerComponents = findViewById(R.id.container_component_values);
        containerBandpass = findViewById(R.id.container_band_params);
        containerRipple = findViewById(R.id.container_ripple); // ADD THIS LINE
        cardActiveComponents = findViewById(R.id.card_active_components); // ADD THIS LINE
        cardPassiveComponents = findViewById(R.id.card_passive_components); // ADD THIS LINE

        editCutoffFreq = findViewById(R.id.edit_cutoff_frequency);
        editBandwidth = findViewById(R.id.edit_bandwidth); // CHANGE THIS - use correct ID
        editRipple = findViewById(R.id.edit_ripple); // ADD THIS LINE
        editCapacitor = findViewById(R.id.edit_capacitance_filter);
        editResistor = findViewById(R.id.edit_resistance_filter);
    }


    private void setupSpinners() {
        ArrayAdapter<String> orderAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, filterOrders);
        orderAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerOrder.setAdapter(orderAdapter);
        spinnerOrder.setSelection(1); // Default to 2nd order
    }

//    private void setupClickListeners() {
//        radioGroupFilterType.setOnCheckedChangeListener((group, checkedId) -> {
//            updateVisibility();
//            updateFormula();
//        });
//
//        radioGroupImplementation.setOnCheckedChangeListener((group, checkedId) -> {
//            updateVisibility();
//            updateFormula();
//        });
//
//        radioGroupResponse.setOnCheckedChangeListener((group, checkedId) -> {
//            updateVisibility();
//            updateFormula();
//        });
//
//        spinnerOrder.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
//            @Override
//            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
//                updateFormula();
//            }
//
//            @Override
//            public void onNothingSelected(AdapterView<?> parent) {}
//        });
//
//        btnCalculate.setOnClickListener(v -> calculateFilter());
//        btnClear.setOnClickListener(v -> clearAll());
//    }

    private void setupClickListeners() {
        radioGroupFilterType.setOnCheckedChangeListener((group, checkedId) -> {
            updateVisibility();
            updateFormula();
        });

        radioGroupImplementation.setOnCheckedChangeListener((group, checkedId) -> {
            updateVisibility();
            updateFormula();
        });

        // Add null check for radioGroupResponse
        if (radioGroupResponse != null) {
            radioGroupResponse.setOnCheckedChangeListener((group, checkedId) -> {
                updateVisibility();
                updateFormula();
            });
        }

        spinnerOrder.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                updateFormula();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        btnCalculate.setOnClickListener(v -> calculateFilter());
        btnClear.setOnClickListener(v -> clearAll());
    }

    private void updateVisibility() {
        int filterType = radioGroupFilterType.getCheckedRadioButtonId();
        int implementation = radioGroupImplementation.getCheckedRadioButtonId();
        int response = radioGroupResponse.getCheckedRadioButtonId();

        // Show bandwidth input for bandpass/bandstop filters
        containerBandpass.setVisibility(
                (filterType == R.id.radio_band_pass || filterType == R.id.radio_band_stop)
                        ? View.VISIBLE : View.GONE);

        // Show ripple input for Chebyshev response
        containerRipple.setVisibility(
                response == R.id.radio_chebyshev ? View.VISIBLE : View.GONE);

        // Show component inputs
        containerComponents.setVisibility(View.VISIBLE);

        // Show appropriate component card
        if (implementation == R.id.radio_active) {
            cardActiveComponents.setVisibility(View.VISIBLE);
            cardPassiveComponents.setVisibility(View.GONE);
        } else {
            cardActiveComponents.setVisibility(View.GONE);
            cardPassiveComponents.setVisibility(View.VISIBLE);
        }
    }

    private void updateFormula() {
        int filterType = radioGroupFilterType.getCheckedRadioButtonId();
        int implementation = radioGroupImplementation.getCheckedRadioButtonId();
        int response = radioGroupResponse.getCheckedRadioButtonId();
        int order = Integer.parseInt(spinnerOrder.getSelectedItem().toString());

        StringBuilder formula = new StringBuilder();

        // Filter type
        String filterName = "";
        if (filterType == R.id.radio_low_pass) filterName = "Low-pass";
        else if (filterType == R.id.radio_high_pass) filterName = "High-pass";
        else if (filterType == R.id.radio_band_pass) filterName = "Band-pass";
        else if (filterType == R.id.radio_band_stop) filterName = "Band-stop";

        // Response type
        String responseName = "";
        if (response == R.id.radio_butterworth) responseName = "Butterworth";
        else if (response == R.id.radio_chebyshev) responseName = "Chebyshev";
        else if (response == R.id.radio_bessel) responseName = "Bessel";

        // Implementation
        String implName = implementation == R.id.radio_active ? "Active" : "Passive";

        formula.append(String.format("%s %s %s Filter (Order %d)\n\n",
                implName, responseName, filterName, order));

        // Add specific formulas based on filter type
        if (filterType == R.id.radio_low_pass) {
            formula.append("Transfer Function:\n");
            formula.append("H(s) = K / (1 + s/ωc)^n\n\n");
            if (implementation == R.id.radio_passive) {
                formula.append("Cutoff Frequency:\n");
                formula.append("fc = 1 / (2πRC)\n");
                formula.append("ωc = 2πfc\n\n");
            } else {
                formula.append("Sallen-Key Configuration:\n");
                formula.append("fc = 1 / (2π√(R1×R2×C1×C2))\n");
                formula.append("Gain = 1 + (R4/R3)\n\n");
            }
        } else if (filterType == R.id.radio_high_pass) {
            formula.append("Transfer Function:\n");
            formula.append("H(s) = K×(s/ωc)^n / (1 + s/ωc)^n\n\n");
            if (implementation == R.id.radio_passive) {
                formula.append("Cutoff Frequency:\n");
                formula.append("fc = 1 / (2πRC)\n");
            } else {
                formula.append("Sallen-Key Configuration:\n");
                formula.append("fc = 1 / (2π√(R1×R2×C1×C2))\n");
            }
        } else if (filterType == R.id.radio_band_pass) {
            formula.append("Transfer Function:\n");
            formula.append("H(s) = K×(s/Q) / (s² + s×ωo/Q + ωo²)\n\n");
            formula.append("Center Frequency: fo = √(fL × fH)\n");
            formula.append("Bandwidth: BW = fH - fL\n");
            formula.append("Quality Factor: Q = fo/BW\n\n");
        } else if (filterType == R.id.radio_band_stop) {
            formula.append("Transfer Function:\n");
            formula.append("H(s) = K×(s² + ωo²) / (s² + s×ωo/Q + ωo²)\n\n");
            formula.append("Notch Frequency: fo\n");
            formula.append("Quality Factor: Q = fo/BW\n\n");
        }

        // Add response characteristics
        if (response == R.id.radio_butterworth) {
            formula.append("Butterworth Response:\n");
            formula.append("• Maximally flat passband\n");
            formula.append("• -3dB at cutoff frequency\n");
            formula.append("• Roll-off: -20n dB/decade\n");
        } else if (response == R.id.radio_chebyshev) {
            formula.append("Chebyshev Response:\n");
            formula.append("• Equiripple in passband\n");
            formula.append("• Steeper roll-off than Butterworth\n");
            formula.append("• Ripple factor determines passband variation\n");
        } else if (response == R.id.radio_bessel) {
            formula.append("Bessel Response:\n");
            formula.append("• Linear phase response\n");
            formula.append("• Constant group delay\n");
            formula.append("• Slower roll-off than Butterworth\n");
        }

        textFormula.setText(formula.toString());
    }

    private void calculateFilter() {
        String cutoffStr = editCutoffFreq.getText().toString();

        if (TextUtils.isEmpty(cutoffStr)) {
            Toast.makeText(this, "Please enter cutoff frequency", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double cutoffFreq = Double.parseDouble(cutoffStr);
            int filterType = radioGroupFilterType.getCheckedRadioButtonId();
            int implementation = radioGroupImplementation.getCheckedRadioButtonId();
            int response = radioGroupResponse.getCheckedRadioButtonId();
            int order = Integer.parseInt(spinnerOrder.getSelectedItem().toString());

            StringBuilder result = new StringBuilder();
            result.append("Filter Design Results:\n\n");

            // Basic parameters
            result.append(String.format("Cutoff Frequency: %.2f Hz\n", cutoffFreq));
            result.append(String.format("Angular Frequency: %.2f rad/s\n", 2 * Math.PI * cutoffFreq));
            result.append(String.format("Filter Order: %d\n", order));
            result.append(String.format("Roll-off Rate: %.1f dB/decade\n\n", 20.0 * order));

            // Handle bandpass/bandstop specific calculations
            if (filterType == R.id.radio_band_pass || filterType == R.id.radio_band_stop) {
                String bandwidthStr = editBandwidth.getText().toString();
                if (!TextUtils.isEmpty(bandwidthStr)) {
                    double bandwidth = Double.parseDouble(bandwidthStr);
                    double lowerFreq = cutoffFreq - bandwidth / 2;
                    double upperFreq = cutoffFreq + bandwidth / 2;
                    double qualityFactor = cutoffFreq / bandwidth;

                    result.append(String.format("Center Frequency: %.2f Hz\n", cutoffFreq));
                    result.append(String.format("Bandwidth: %.2f Hz\n", bandwidth));
                    result.append(String.format("Lower Frequency: %.2f Hz\n", lowerFreq));
                    result.append(String.format("Upper Frequency: %.2f Hz\n", upperFreq));
                    result.append(String.format("Quality Factor: %.2f\n\n", qualityFactor));
                }
            }

            // Component calculations
            if (implementation == R.id.radio_passive) {
                calculatePassiveComponents(result, cutoffFreq, filterType, order);
            } else {
                calculateActiveComponents(result, cutoffFreq, filterType, order);
            }

            // Response characteristics
            calculateResponseCharacteristics(result, response, order);

            textResult.setText(result.toString());

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid numbers", Toast.LENGTH_SHORT).show();
        }
    }

    private void calculatePassiveComponents(StringBuilder result, double cutoffFreq,
                                            int filterType, int order) {
        result.append("Passive Component Values:\n");

        String capacitorStr = editCapacitor.getText().toString();
        String resistorStr = editResistor.getText().toString();

        if (!TextUtils.isEmpty(capacitorStr)) {
            double capacitor = Double.parseDouble(capacitorStr) * 1e-6; // Convert µF to F
            double resistor = 1.0 / (2 * Math.PI * cutoffFreq * capacitor);

            result.append(String.format("Given C = %.2f µF\n", capacitor * 1e6));
            result.append(String.format("Calculated R = %.2f Ω\n", resistor));

            // Suggest standard resistor values
            double[] standardValues = {1.0, 1.2, 1.5, 1.8, 2.2, 2.7, 3.3, 3.9, 4.7, 5.6, 6.8, 8.2};
            double closestValue = findClosestStandardValue(resistor, standardValues);
            result.append(String.format("Nearest Standard R = %.2f Ω\n", closestValue));

        } else if (!TextUtils.isEmpty(resistorStr)) {
            double resistor = Double.parseDouble(resistorStr);
            double capacitor = 1.0 / (2 * Math.PI * cutoffFreq * resistor);

            result.append(String.format("Given R = %.2f Ω\n", resistor));
            result.append(String.format("Calculated C = %.2f µF\n", capacitor * 1e6));
            result.append(String.format("Calculated C = %.2f nF\n", capacitor * 1e9));
            result.append(String.format("Calculated C = %.2f pF\n", capacitor * 1e12));
        }else {
            // Default calculation with C = 1µF
            double capacitor = 1e-6;
            double resistor = 1.0 / (2 * Math.PI * cutoffFreq * capacitor);
            result.append(String.format("Required R = %.2f Ω\n", resistor));
            result.append(String.format("Required C = 1.00 µF\n"));
        }

        result.append("\nFor higher order filters:\n");
        if (order == 2) {
            result.append("Use cascaded RC sections or RLC circuit\n");
            result.append("L = R²C / 4 (for critically damped)\n");
        } else if (order > 2) {
            result.append("Use cascaded sections of lower order\n");
            result.append("Each section contributes -20dB/decade\n");
        }
        result.append("\n");
    }

    private void calculateActiveComponents(StringBuilder result, double cutoffFreq,
                                           int filterType, int order) {
        result.append("Active Filter Design (Sallen-Key):\n");

        // Standard design approach
        double C = 1e-6; // 1µF standard
        double R = 1.0 / (2 * Math.PI * cutoffFreq * C);

        result.append(String.format("Standard Design (C1 = C2 = 1µF):\n"));
        result.append(String.format("R1 = R2 = %.2f Ω\n", R));

        // Gain calculation
        result.append("\nGain Setting Resistors:\n");
        result.append("For unity gain: Connect output to non-inverting input\n");
        result.append("For gain K: R4/R3 = K-1\n");
        result.append("Example: For K=2, use R3=10kΩ, R4=10kΩ\n\n");

        // Op-amp requirements
        result.append("Op-Amp Requirements:\n");
        double gbw = cutoffFreq * 100; // Rule of thumb: GBW > 100 × fc
        result.append(String.format("Minimum GBW: %.0f Hz\n", gbw));
        result.append("Recommended Op-Amps:\n");
        if (cutoffFreq < 1000) {
            result.append("• TL071/TL081 (Low frequency)\n");
        } else if (cutoffFreq < 100000) {
            result.append("• LM358/LM324 (Audio frequency)\n");
        } else {
            result.append("• LM318/AD8066 (High frequency)\n");
        }
        result.append("\n");

        // Multiple feedback topology for higher order
        if (order > 2) {
            result.append("Higher Order Implementation:\n");
            result.append("Use cascaded 2nd order sections\n");
            result.append(String.format("Number of sections: %d\n", (order + 1) / 2));
            if (order % 2 == 1) {
                result.append("Plus one 1st order section\n");
            }
        }
    }

    private void calculateResponseCharacteristics(StringBuilder result, int response, int order) {
        result.append("Response Characteristics:\n");

        if (response == R.id.radio_butterworth) {
            result.append("Butterworth Response:\n");
            result.append("• Magnitude at fc: -3.00 dB\n");
            result.append("• Phase at fc: -45° × order\n");
            result.append(String.format("• Phase at fc: %.1f°\n", -45.0 * order));
            result.append("• Group delay variation: Minimal\n");

        } else if (response == R.id.radio_chebyshev) {
            String rippleStr = editRipple.getText().toString();
            double ripple = TextUtils.isEmpty(rippleStr) ? 0.5 : Double.parseDouble(rippleStr);

            result.append("Chebyshev Response:\n");
            result.append(String.format("• Passband ripple: %.2f dB\n", ripple));
            result.append("• Steeper roll-off than Butterworth\n");
            result.append("• Phase response: Non-linear\n");

            // Calculate ripple factor
            double epsilon = Math.sqrt(Math.pow(10, ripple/10) - 1);
            result.append(String.format("• Ripple factor (ε): %.4f\n", epsilon));

        } else if (response == R.id.radio_bessel) {
            result.append("Bessel Response:\n");
            result.append("• Linear phase response\n");
            result.append("• Constant group delay\n");
            result.append("• Best transient response\n");
            result.append("• Slower roll-off rate\n");
        }

        // Attenuation calculations
        result.append("\nAttenuation at various frequencies:\n");
        double[] frequencies = {2, 5, 10, 100};
        for (double factor : frequencies) {
            double attenuation = 20 * order * Math.log10(factor);
            result.append(String.format("At %dx fc: %.1f dB\n", (int)factor, attenuation));
        }
    }

    private double findClosestStandardValue(double value, double[] standardValues) {
        double magnitude = Math.pow(10, Math.floor(Math.log10(value)));
        double normalizedValue = value / magnitude;

        double closest = standardValues[0];
        double minDiff = Math.abs(normalizedValue - closest);

        for (double standard : standardValues) {
            double diff = Math.abs(normalizedValue - standard);
            if (diff < minDiff) {
                minDiff = diff;
                closest = standard;
            }
        }

        return closest * magnitude;
    }

    private void clearAll() {
        editCutoffFreq.setText("");
        editBandwidth.setText("");
        editRipple.setText("");
        editCapacitor.setText("");
        editResistor.setText("");
        textResult.setText("Filter design results will appear here");
        radioGroupFilterType.check(R.id.radio_low_pass);
        radioGroupImplementation.check(R.id.radio_passive);
        radioGroupResponse.check(R.id.radio_butterworth);
        spinnerOrder.setSelection(1);
        updateVisibility();
        updateFormula();
    }

}