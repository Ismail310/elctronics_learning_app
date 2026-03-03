package com.applov.electronica.Activities;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.applov.electronica.R;

public class OpAmpActivity extends AppCompatActivity {

    private RadioGroup radioGroupOpAmpType;
    private LinearLayout containerInverting, containerNonInverting, containerSumming,
            containerIntegrator, containerDifferentiator, containerComparator;
    private EditText editR1, editR2, editRf, editC, editVin, editVref;
    private EditText editV1, editV2, editV3, editR1Sum, editR2Sum, editR3Sum;
    private Button btnCalculate, btnClear;
    private TextView textFormula, textResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_op_amp);

        initViews();
        setupClickListeners();
        updateVisibility();
        updateFormula();
    }

    private void initViews() {
        radioGroupOpAmpType = findViewById(R.id.radio_group_opamp_config);
        containerInverting = findViewById(R.id.container_basic_amp);
        containerNonInverting = findViewById(R.id.container_basic_amp); // Same container for both
        containerSumming = findViewById(R.id.container_differential); // Use differential container
        containerIntegrator = findViewById(R.id.container_integrator_diff);
        containerDifferentiator = findViewById(R.id.container_integrator_diff); // Same container
        containerComparator = findViewById(R.id.container_basic_amp); // Use basic amp container

        editR1 = findViewById(R.id.edit_r1);
        editR2 = findViewById(R.id.edit_r2);

        editV1 = findViewById(R.id.edit_v1);
        editV2 = findViewById(R.id.edit_v2);


        btnCalculate = findViewById(R.id.btn_calculate);
        btnClear = findViewById(R.id.btn_clear);
        textFormula = findViewById(R.id.text_formula);
        textResult = findViewById(R.id.text_result);

        editRf = findViewById(R.id.edit_feedback_resistance);
        editC = findViewById(R.id.edit_capacitance_rc);
        editVin = findViewById(R.id.edit_input_voltage);
        editVref = findViewById(R.id.edit_v1); // Use v1 for reference voltage
        editV3 = findViewById(R.id.edit_v2); // Use v2 for third voltage
        editR1Sum = findViewById(R.id.edit_r1);
        editR2Sum = findViewById(R.id.edit_r2);
        editR3Sum = findViewById(R.id.edit_r3);
    }

    private void setupClickListeners() {
        radioGroupOpAmpType.setOnCheckedChangeListener((group, checkedId) -> {
            updateVisibility();
            updateFormula();
        });

        btnCalculate.setOnClickListener(v -> calculateOpAmp());
        btnClear.setOnClickListener(v -> clearAll());
    }

    private void updateVisibility() {
        int selectedType = radioGroupOpAmpType.getCheckedRadioButtonId();

        // Hide all containers first
        containerInverting.setVisibility(View.GONE);
        containerNonInverting.setVisibility(View.GONE);
        containerSumming.setVisibility(View.GONE);
        containerIntegrator.setVisibility(View.GONE);
        containerDifferentiator.setVisibility(View.GONE);
        containerComparator.setVisibility(View.GONE);

        // Show relevant container
        if (selectedType == R.id.radio_inverting) {
            containerInverting.setVisibility(View.VISIBLE);
        } else if (selectedType == R.id.radio_non_inverting) {
            containerNonInverting.setVisibility(View.VISIBLE);
        } else if (selectedType == R.id.radio_summing) {
            containerSumming.setVisibility(View.VISIBLE);
        } else if (selectedType == R.id.radio_integrator) {
            containerIntegrator.setVisibility(View.VISIBLE);
        } else if (selectedType == R.id.radio_differentiator) {
            containerDifferentiator.setVisibility(View.VISIBLE);
        } else if (selectedType == R.id.radio_comparator) {
            containerComparator.setVisibility(View.VISIBLE);
        }
    }

    private void updateFormula() {
        int selectedType = radioGroupOpAmpType.getCheckedRadioButtonId();
        String formula = "";

        if (selectedType == R.id.radio_inverting) {
            formula = "Inverting Amplifier:\n\n" +
                    "Vout = -(Rf/R1) × Vin\n" +
                    "Gain = -Rf/R1\n\n" +
                    "Input Impedance: Zin ≈ R1\n" +
                    "Output Impedance: Zout ≈ 0\n\n" +
                    "Virtual Short: V+ = V- = 0V\n" +
                    "Current through R1 = Current through Rf";

        } else if (selectedType == R.id.radio_non_inverting) {
            formula = "Non-Inverting Amplifier:\n\n" +
                    "Vout = (1 + Rf/R1) × Vin\n" +
                    "Gain = 1 + Rf/R1\n\n" +
                    "Input Impedance: Zin ≈ ∞\n" +
                    "Output Impedance: Zout ≈ 0\n\n" +
                    "Virtual Short: V+ = V- = Vin\n" +
                    "For unity gain buffer: Rf = 0, R1 = ∞";

        } else if (selectedType == R.id.radio_summing) {
            formula = "Summing Amplifier:\n\n" +
                    "Vout = -Rf × (V1/R1 + V2/R2 + V3/R3)\n" +
                    "Vout = -(Rf/R1)×V1 - (Rf/R2)×V2 - (Rf/R3)×V3\n\n" +
                    "For equal gains (R1=R2=R3=R):\n" +
                    "Vout = -(Rf/R) × (V1 + V2 + V3)\n\n" +
                    "Virtual ground at inverting input";

        } else if (selectedType == R.id.radio_integrator) {
            formula = "Integrator Circuit:\n\n" +
                    "Vout = -(1/RC) × ∫Vin dt + Vout(0)\n\n" +
                    "For step input:\n" +
                    "Vout = -(Vin/RC) × t\n\n" +
                    "Time constant: τ = RC\n" +
                    "Integration rate: 1/RC V/s per input volt\n\n" +
                    "Frequency response: |H(jω)| = 1/(ωRC)";

        } else if (selectedType == R.id.radio_differentiator) {
            formula = "Differentiator Circuit:\n\n" +
                    "Vout = -RC × (dVin/dt)\n\n" +
                    "For ramp input (Vin = at):\n" +
                    "Vout = -RC × a\n\n" +
                    "Time constant: τ = RC\n" +
                    "Differentiation gain: RC\n\n" +
                    "Frequency response: |H(jω)| = ωRC\n" +
                    "Note: Prone to noise amplification";

        } else if (selectedType == R.id.radio_comparator) {
            formula = "Comparator Circuit:\n\n" +
                    "If Vin > Vref: Vout = +Vsat\n" +
                    "If Vin < Vref: Vout = -Vsat\n\n" +
                    "Typical Vsat = ±(Vcc - 1.5V)\n\n" +
                    "For single supply:\n" +
                    "Vout = 0V or Vcc\n\n" +
                    "Hysteresis can be added with positive feedback";
        }

        textFormula.setText(formula);
    }
    private void calculateOpAmp() {
        int selectedType = radioGroupOpAmpType.getCheckedRadioButtonId();
        if (selectedType == R.id.radio_inverting) {
            calculateInverting();
        } else if (selectedType == R.id.radio_non_inverting) {
            calculateNonInverting();
        } else if (selectedType == R.id.radio_summing) {
            calculateSumming();
        } else if (selectedType == R.id.radio_integrator) {
            calculateIntegrator();
        } else if (selectedType == R.id.radio_differentiator) {
            calculateDifferentiator();
        } else if (selectedType == R.id.radio_comparator) {
            calculateComparator();
        }
    }

    private void calculateInverting() {
        String r1Str = editR1.getText().toString();
        String rfStr = editRf.getText().toString();
        String vinStr = editVin.getText().toString();

        if (TextUtils.isEmpty(r1Str) || TextUtils.isEmpty(rfStr)) {
            Toast.makeText(this, "Please enter R1 and Rf values", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double r1 = Double.parseDouble(r1Str);
            double rf = Double.parseDouble(rfStr);
            double vin = TextUtils.isEmpty(vinStr) ? 1.0 : Double.parseDouble(vinStr);

            double gain = -rf / r1;
            double vout = gain * vin;
            double inputCurrent = vin / r1;
            double feedbackCurrent = vout / rf;

            StringBuilder result = new StringBuilder();
            result.append("Inverting Amplifier Results:\n\n");
            result.append(String.format("Input Resistance R1: %.2f Ω\n", r1));
            result.append(String.format("Feedback Resistance Rf: %.2f Ω\n", rf));
            result.append(String.format("Input Voltage: %.3f V\n", vin));
            result.append("\nCalculated Values:\n");
            result.append(String.format("Voltage Gain: %.3f\n", gain));
            result.append(String.format("Gain (dB): %.2f dB\n", 20 * Math.log10(Math.abs(gain))));
            result.append(String.format("Output Voltage: %.3f V\n", vout));
            result.append("\nCurrent Analysis:\n");
            result.append(String.format("Input Current: %.6f A (%.3f mA)\n", inputCurrent, inputCurrent * 1000));
            result.append(String.format("Feedback Current: %.6f A (%.3f mA)\n", Math.abs(feedbackCurrent), Math.abs(feedbackCurrent) * 1000));
            result.append("\nCircuit Characteristics:\n");
            result.append(String.format("Input Impedance: %.2f Ω\n", r1));
            result.append("Output Impedance: ~0 Ω\n");
            result.append("Phase Shift: 180°\n");

            // Bandwidth estimation
            result.append("\nBandwidth Considerations:\n");
            result.append("Gain-Bandwidth Product (GBP) limits performance\n");
            result.append(String.format("For GBP = 1MHz: BW ≈ %.0f kHz\n", 1000 / Math.abs(gain)));

            textResult.setText(result.toString());

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid numbers", Toast.LENGTH_SHORT).show();
        }
    }

    private void calculateNonInverting() {
        String r1Str = editR1.getText().toString();
        String rfStr = editRf.getText().toString();
        String vinStr = editVin.getText().toString();

        if (TextUtils.isEmpty(r1Str) || TextUtils.isEmpty(rfStr)) {
            Toast.makeText(this, "Please enter R1 and Rf values", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double r1 = Double.parseDouble(r1Str);
            double rf = Double.parseDouble(rfStr);
            double vin = TextUtils.isEmpty(vinStr) ? 1.0 : Double.parseDouble(vinStr);

            double gain = 1 + (rf / r1);
            double vout = gain * vin;
            double feedbackVoltage = vout * r1 / (r1 + rf);
            double feedbackCurrent = vout / (r1 + rf);

            StringBuilder result = new StringBuilder();
            result.append("Non-Inverting Amplifier Results:\n\n");
            result.append(String.format("Input Resistance R1: %.2f Ω\n", r1));
            result.append(String.format("Feedback Resistance Rf: %.2f Ω\n", rf));
            result.append(String.format("Input Voltage: %.3f V\n", vin));
            result.append("\nCalculated Values:\n");
            result.append(String.format("Voltage Gain: %.3f\n", gain));
            result.append(String.format("Gain (dB): %.2f dB\n", 20 * Math.log10(gain)));
            result.append(String.format("Output Voltage: %.3f V\n", vout));
            result.append("\nVoltage Divider Analysis:\n");
            result.append(String.format("Feedback Voltage: %.3f V\n", feedbackVoltage));
            result.append(String.format("Feedback Current: %.6f A (%.3f mA)\n", feedbackCurrent, feedbackCurrent * 1000));
            result.append("\nCircuit Characteristics:\n");
            result.append("Input Impedance: Very High (~MΩ)\n");
            result.append("Output Impedance: ~0 Ω\n");
            result.append("Phase Shift: 0°\n");

            // Special cases
            if (Math.abs(rf) < 0.001) {
                result.append("\nUnity Gain Buffer Configuration:\n");
                result.append("Gain = 1 (0 dB)\n");
                result.append("Perfect impedance converter\n");
            }

            textResult.setText(result.toString());

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid numbers", Toast.LENGTH_SHORT).show();
        }
    }

    private void calculateSumming() {
        String v1Str = editV1.getText().toString();
        String v2Str = editV2.getText().toString();
        String v3Str = editV3.getText().toString();
        String r1Str = editR1Sum.getText().toString();
        String r2Str = editR2Sum.getText().toString();
        String r3Str = editR3Sum.getText().toString();
        String rfStr = editRf.getText().toString();

        if (TextUtils.isEmpty(rfStr)) {
            Toast.makeText(this, "Please enter Rf value", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double rf = Double.parseDouble(rfStr);
            StringBuilder result = new StringBuilder();
            result.append("Summing Amplifier Results:\n\n");
            result.append(String.format("Feedback Resistance Rf: %.2f Ω\n\n", rf));

            double totalOutput = 0;
            double totalCurrent = 0;

            // Process each input
            if (!TextUtils.isEmpty(v1Str) && !TextUtils.isEmpty(r1Str)) {
                double v1 = Double.parseDouble(v1Str);
                double r1 = Double.parseDouble(r1Str);
                double gain1 = -rf / r1;
                double output1 = gain1 * v1;
                double current1 = v1 / r1;

                result.append(String.format("Input 1: V1 = %.3f V, R1 = %.2f Ω\n", v1, r1));
                result.append(String.format("  Gain1 = %.3f, Output1 = %.3f V\n", gain1, output1));
                result.append(String.format("  Current1 = %.6f A\n\n", current1));

                totalOutput += output1;
                totalCurrent += current1;
            }

            if (!TextUtils.isEmpty(v2Str) && !TextUtils.isEmpty(r2Str)) {
                double v2 = Double.parseDouble(v2Str);
                double r2 = Double.parseDouble(r2Str);
                double gain2 = -rf / r2;
                double output2 = gain2 * v2;
                double current2 = v2 / r2;

                result.append(String.format("Input 2: V2 = %.3f V, R2 = %.2f Ω\n", v2, r2));
                result.append(String.format("  Gain2 = %.3f, Output2 = %.3f V\n", gain2, output2));
                result.append(String.format("  Current2 = %.6f A\n\n", current2));

                totalOutput += output2;
                totalCurrent += current2;
            }

            if (!TextUtils.isEmpty(v3Str) && !TextUtils.isEmpty(r3Str)) {
                double v3 = Double.parseDouble(v3Str);
                double r3 = Double.parseDouble(r3Str);
                double gain3 = -rf / r3;
                double output3 = gain3 * v3;
                double current3 = v3 / r3;

                result.append(String.format("Input 3: V3 = %.3f V, R3 = %.2f Ω\n", v3, r3));
                result.append(String.format("  Gain3 = %.3f, Output3 = %.3f V\n", gain3, output3));
                result.append(String.format("  Current3 = %.6f A\n\n", current3));

                totalOutput += output3;
                totalCurrent += current3;
            }

            result.append("Total Results:\n");
            result.append(String.format("Total Output Voltage: %.3f V\n", totalOutput));
            result.append(String.format("Total Input Current: %.6f A (%.3f mA)\n", totalCurrent, totalCurrent * 1000));
            result.append(String.format("Feedback Current: %.6f A (%.3f mA)\n", Math.abs(totalOutput / rf), Math.abs(totalOutput / rf) * 1000));

            textResult.setText(result.toString());

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid numbers", Toast.LENGTH_SHORT).show();
        }
    }

    private void calculateIntegrator() {
        String r1Str = editR1.getText().toString();
        String cStr = editC.getText().toString();
        String vinStr = editVin.getText().toString();

        if (TextUtils.isEmpty(r1Str) || TextUtils.isEmpty(cStr)) {
            Toast.makeText(this, "Please enter R and C values", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double r1 = Double.parseDouble(r1Str);
            double c = Double.parseDouble(cStr) * 1e-6; // Convert µF to F
            double vin = TextUtils.isEmpty(vinStr) ? 1.0 : Double.parseDouble(vinStr);

            double timeConstant = r1 * c;
            double integrationRate = 1.0 / timeConstant;

            StringBuilder result = new StringBuilder();
            result.append("Integrator Circuit Results:\n\n");
            result.append(String.format("Resistance R: %.2f Ω\n", r1));
            result.append(String.format("Capacitance C: %.2f µF\n", c * 1e6));
            result.append(String.format("Input Voltage: %.3f V\n", vin));
            result.append("\nTime Domain Analysis:\n");
            result.append(String.format("Time Constant τ = RC: %.6f s\n", timeConstant));
            result.append(String.format("Integration Rate: %.3f V/s per input volt\n", integrationRate));

            // For step input
            result.append("\nFor Step Input Response:\n");
            result.append(String.format("Vout(t) = -%.3f × t (V)\n", vin * integrationRate));
            result.append("Output is a ramp with negative slope\n");

            // Frequency response
            result.append("\nFrequency Response:\n");
            double[] frequencies = {1, 10, 100, 1000, 10000};
            for (double freq : frequencies) {
                double omega = 2 * Math.PI * freq;
                double magnitude = 1.0 / (omega * r1 * c);
                double phase = -90; // -π/2 radians
                result.append(String.format("At %.0f Hz: |H| = %.3f, ∠H = %.0f°\n", freq, magnitude, phase));
            }

            result.append("\nPractical Considerations:\n");
            result.append("• Add feedback resistor Rf >> R for DC stability\n");
            result.append("• Rf = 10R to 100R typically\n");
            result.append("• Input bias current causes output drift\n");
            result.append("• Use FET input op-amps for low drift\n");

            textResult.setText(result.toString());

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid numbers", Toast.LENGTH_SHORT).show();
        }
    }

    private void calculateDifferentiator() {
        String r1Str = editR1.getText().toString();
        String cStr = editC.getText().toString();
        String vinStr = editVin.getText().toString();

        if (TextUtils.isEmpty(r1Str) || TextUtils.isEmpty(cStr)) {
            Toast.makeText(this, "Please enter R and C values", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double r1 = Double.parseDouble(r1Str);
            double c = Double.parseDouble(cStr) * 1e-6; // Convert µF to F
            double vin = TextUtils.isEmpty(vinStr) ? 1.0 : Double.parseDouble(vinStr);

            double timeConstant = r1 * c;
            double differentiationGain = timeConstant;

            StringBuilder result = new StringBuilder();
            result.append("Differentiator Circuit Results:\n\n");
            result.append(String.format("Resistance R: %.2f Ω\n", r1));
            result.append(String.format("Capacitance C: %.2f µF\n", c * 1e6));
            result.append(String.format("Input Voltage: %.3f V\n", vin));
            result.append("\nTime Domain Analysis:\n");
            result.append(String.format("Time Constant τ = RC: %.6f s\n", timeConstant));
            result.append(String.format("Differentiation Gain: %.6f V⋅s\n", differentiationGain));
            result.append("\nFor Ramp Input (Vin = at):\n");
            result.append(String.format("Vout = -%.6f × a (constant output)\n", differentiationGain));
            result.append("where 'a' is the ramp rate (V/s)\n");

            // Frequency response
            result.append("\nFrequency Response:\n");
            double[] frequencies = {1, 10, 100, 1000, 10000};
            for (double freq : frequencies) {
                double omega = 2 * Math.PI * freq;
                double magnitude = omega * r1 * c;
                double phase = 90; // π/2 radians
                result.append(String.format("At %.0f Hz: |H| = %.3f, ∠H = %.0f°\n", freq, magnitude, phase));
            }

            result.append("\nPractical Considerations:\n");
            result.append("• High frequency noise amplification\n");
            result.append("• Add series resistor Rs with C for stability\n");
            result.append("• Rs = R/10 typically\n");
            result.append("• Add parallel capacitor Cf with R for HF rolloff\n");
            result.append("• Cf << C for proper operation\n");

            // Stability analysis
            double breakFreq = 1.0 / (2 * Math.PI * timeConstant);
            result.append(String.format("\nBreak Frequency: %.2f Hz\n", breakFreq));
            result.append("Above this frequency, gain increases at +20dB/decade\n");

            textResult.setText(result.toString());

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid numbers", Toast.LENGTH_SHORT).show();
        }
    }

    private void calculateComparator() {
        String vinStr = editVin.getText().toString();
        String vrefStr = editVref.getText().toString();

        if (TextUtils.isEmpty(vrefStr)) {
            Toast.makeText(this, "Please enter reference voltage", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double vref = Double.parseDouble(vrefStr);
            double vin = TextUtils.isEmpty(vinStr) ? 0.0 : Double.parseDouble(vinStr);

            // Assume ±12V supply for calculation
            double vSatPos = 11.5; // Typical positive saturation
            double vSatNeg = -11.5; // Typical negative saturation

            double vout = (vin > vref) ? vSatPos : vSatNeg;
            String state = (vin > vref) ? "HIGH" : "LOW";

            StringBuilder result = new StringBuilder();
            result.append("Comparator Circuit Results:\n\n");
            result.append(String.format("Input Voltage: %.3f V\n", vin));
            result.append(String.format("Reference Voltage: %.3f V\n", vref));
            result.append(String.format("Output Voltage: %.1f V\n", vout));
            result.append(String.format("Output State: %s\n\n", state));

            result.append("Switching Analysis:\n");
            if (vin > vref) {
                result.append("Vin > Vref → Output = +Vsat\n");
                result.append("Non-inverting input is more positive\n");
            } else {
                result.append("Vin < Vref → Output = -Vsat\n");
                result.append("Inverting input is more positive\n");
            }

            result.append("\nTypical Specifications:\n");
            result.append("• Switching threshold: Vref\n");
            result.append("• Output swing: ±(Vcc - 1.5V)\n");
            result.append("• Propagation delay: 100ns - 10µs\n");
            result.append("• Input offset voltage: 1-10mV\n");

            result.append("\nHysteresis Design:\n");
            result.append("For noise immunity, add positive feedback:\n");
            result.append("Rhyst = R × (Vsat/Vhyst - 1)\n");
            result.append("where Vhyst is desired hysteresis voltage\n");

            // Calculate hysteresis example
            double vhyst = 0.1; // 100mV hysteresis example
            double r = 10000; // 10kΩ example
            double rhyst = r * (vSatPos / vhyst - 1);
            result.append(String.format("\nExample: For 100mV hysteresis with R=10kΩ:\n"));
            result.append(String.format("Rhyst = %.0f Ω\n", rhyst));

            result.append("\nApplications:\n");
            result.append("• Zero-crossing detector\n");
            result.append("• Level detector\n");
            result.append("• Square wave generator\n");
            result.append("• ADC input conditioning\n");

            textResult.setText(result.toString());

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid numbers", Toast.LENGTH_SHORT).show();
        }
    }

    private void clearAll() {
        editR1.setText("");
        editR2.setText("");
        editRf.setText("");
        editC.setText("");
        editVin.setText("");
        editVref.setText("");
        editV1.setText("");
        editV2.setText("");
        editV3.setText("");
        editR1Sum.setText("");
        editR2Sum.setText("");
        editR3Sum.setText("");
        textResult.setText("Op-amp calculation results will appear here");
        radioGroupOpAmpType.check(R.id.radio_inverting);
        updateVisibility();
        updateFormula();
    }


}