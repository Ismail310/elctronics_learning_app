package com.applov.electronica.Activities;

import android.os.Bundle;
import android.text.TextUtils;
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

public class InductorActivity extends AppCompatActivity {

    private RadioGroup radioGroupInductorType;
    private LinearLayout containerInductance, containerInductiveReactance,
            containerEnergyStorage, containerRlCircuit;

    // Inductance calculation fields
    private EditText editTurns, editCoreArea, editCoreLength, editPermeability;

    // Inductive reactance fields
    private EditText editInductance, editFrequencyReactance;

    // Energy storage fields
    private EditText editInductanceEnergy, editCurrent;

    // RL circuit fields
    private EditText editResistanceRl, editInductanceRl;

    private Button btnCalculate, btnClear;
    private TextView textFormula, textResult;

    // Constants
    private static final double MU_0 = 4 * Math.PI * 1e-7; // Permeability of free space


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_inductor);

        initViews();
        setupClickListeners();
        updateFormula();
    }

    private void initViews() {
        // Radio Group
        radioGroupInductorType = findViewById(R.id.radio_group_inductor_type);

        // Containers
        containerInductance = findViewById(R.id.container_inductance);
        containerInductiveReactance = findViewById(R.id.container_inductive_reactance);
        containerEnergyStorage = findViewById(R.id.container_energy_storage);
        containerRlCircuit = findViewById(R.id.container_rl_circuit);

        // Inductance calculation fields
        editTurns = findViewById(R.id.edit_turns);
        editCoreArea = findViewById(R.id.edit_core_area);
        editCoreLength = findViewById(R.id.edit_core_length);
        editPermeability = findViewById(R.id.edit_permeability);

        // Inductive reactance fields
        editInductance = findViewById(R.id.edit_inductance);
        editFrequencyReactance = findViewById(R.id.edit_frequency_reactance);

        // Energy storage fields
        editInductanceEnergy = findViewById(R.id.edit_inductance_energy);
        editCurrent = findViewById(R.id.edit_current);

        // RL circuit fields
        editResistanceRl = findViewById(R.id.edit_resistance_rl);
        editInductanceRl = findViewById(R.id.edit_inductance_rl);

        // Buttons and TextViews
        btnCalculate = findViewById(R.id.btn_calculate);
        btnClear = findViewById(R.id.btn_clear);
        textFormula = findViewById(R.id.text_formula);
        textResult = findViewById(R.id.text_result);
    }

    private void setupClickListeners() {
        radioGroupInductorType.setOnCheckedChangeListener((group, checkedId) -> {
            updateVisibility();
            updateFormula();
        });

        btnCalculate.setOnClickListener(v -> calculateInductor());
        btnClear.setOnClickListener(v -> clearAll());
    }

    private void updateVisibility() {
        int selectedType = radioGroupInductorType.getCheckedRadioButtonId();

        // Hide all containers first
        containerInductance.setVisibility(LinearLayout.GONE);
        containerInductiveReactance.setVisibility(LinearLayout.GONE);
        containerEnergyStorage.setVisibility(LinearLayout.GONE);
        containerRlCircuit.setVisibility(LinearLayout.GONE);

        // Show selected container
        if (selectedType == R.id.radio_inductance) {
            containerInductance.setVisibility(LinearLayout.VISIBLE);
        } else if (selectedType == R.id.radio_inductive_reactance) {
            containerInductiveReactance.setVisibility(LinearLayout.VISIBLE);
        } else if (selectedType == R.id.radio_energy_storage) {
            containerEnergyStorage.setVisibility(LinearLayout.VISIBLE);
        } else if (selectedType == R.id.radio_rl_circuit) {
            containerRlCircuit.setVisibility(LinearLayout.VISIBLE);
        }
    }

    private void updateFormula() {
        int selectedType = radioGroupInductorType.getCheckedRadioButtonId();
        StringBuilder formula = new StringBuilder();

        formula.append("Inductor Formulas:\n\n");

        if (selectedType == R.id.radio_inductance) {
            formula.append("INDUCTANCE CALCULATION\n");
            formula.append("═══════════════════════\n\n");
            formula.append("Basic Inductance Formula:\n");
            formula.append("L = (μ₀ × μᵣ × N² × A) / l\n\n");
            formula.append("Where:\n");
            formula.append("• L = Inductance (H)\n");
            formula.append("• μ₀ = 4π × 10⁻⁷ H/m (permeability of free space)\n");
            formula.append("• μᵣ = Relative permeability of core material\n");
            formula.append("• N = Number of turns\n");
            formula.append("• A = Cross-sectional area of core (m²)\n");
            formula.append("• l = Length of magnetic path (m)\n\n");
            formula.append("Common Core Materials:\n");
            formula.append("• Air core: μᵣ = 1\n");
            formula.append("• Ferrite: μᵣ = 100-3000\n");
            formula.append("• Iron powder: μᵣ = 10-100\n");
            formula.append("• Laminated iron: μᵣ = 200-5000\n");

        } else if (selectedType == R.id.radio_inductive_reactance) {
            formula.append("INDUCTIVE REACTANCE\n");
            formula.append("═══════════════════\n\n");
            formula.append("Inductive Reactance:\n");
            formula.append("XL = 2πfL\n\n");
            formula.append("Where:\n");
            formula.append("• XL = Inductive reactance (Ω)\n");
            formula.append("• f = Frequency (Hz)\n");
            formula.append("• L = Inductance (H)\n\n");
            formula.append("Impedance in AC Circuit:\n");
            formula.append("Z = √(R² + XL²)\n\n");
            formula.append("Phase Angle:\n");
            formula.append("φ = arctan(XL/R)\n\n");
            formula.append("Key Points:\n");
            formula.append("• XL increases with frequency\n");
            formula.append("• At DC (f=0): XL = 0\n");
            formula.append("• Inductor blocks high frequencies\n");

        } else if (selectedType == R.id.radio_energy_storage) {
            formula.append("ENERGY STORAGE\n");
            formula.append("══════════════\n\n");
            formula.append("Energy Stored in Inductor:\n");
            formula.append("E = ½LI²\n\n");
            formula.append("Where:\n");
            formula.append("• E = Energy stored (J)\n");
            formula.append("• L = Inductance (H)\n");
            formula.append("• I = Current through inductor (A)\n\n");
            formula.append("Power in Inductor:\n");
            formula.append("P = L × I × (dI/dt)\n\n");
            formula.append("Voltage-Current Relationship:\n");
            formula.append("V = L × (dI/dt)\n\n");
            formula.append("Key Characteristics:\n");
            formula.append("• Energy stored in magnetic field\n");
            formula.append("• Current cannot change instantaneously\n");
            formula.append("• Opposes changes in current\n");

        } else if (selectedType == R.id.radio_rl_circuit) {
            formula.append("RL CIRCUIT ANALYSIS\n");
            formula.append("═══════════════════\n\n");
            formula.append("Time Constant:\n");
            formula.append("τ = L/R\n\n");
            formula.append("Current Growth (Charging):\n");
            formula.append("i(t) = (V/R) × (1 - e^(-t/τ))\n\n");
            formula.append("Current Decay (Discharging):\n");
            formula.append("i(t) = I₀ × e^(-t/τ)\n\n");
            formula.append("Voltage across Inductor:\n");
            formula.append("vL(t) = V × e^(-t/τ)\n\n");
            formula.append("Where:\n");
            formula.append("• τ = Time constant (s)\n");
            formula.append("• L = Inductance (H)\n");
            formula.append("• R = Resistance (Ω)\n");
            formula.append("• V = Applied voltage (V)\n");
            formula.append("• I₀ = Initial current (A)\n\n");
            formula.append("Time Constants:\n");
            formula.append("• 1τ: 63.2% of final value\n");
            formula.append("• 3τ: 95.0% of final value\n");
            formula.append("• 5τ: 99.3% of final value\n");
        }

        textFormula.setText(formula.toString());
    }

    private void calculateInductor() {
        int selectedType = radioGroupInductorType.getCheckedRadioButtonId();

        try {
            if (selectedType == R.id.radio_inductance) {
                calculateInductance();
            } else if (selectedType == R.id.radio_inductive_reactance) {
                calculateInductiveReactance();
            } else if (selectedType == R.id.radio_energy_storage) {
                calculateEnergyStorage();
            } else if (selectedType == R.id.radio_rl_circuit) {
                calculateRlCircuit();
            }
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid numbers", Toast.LENGTH_SHORT).show();
        }
    }

    private void calculateInductance() {
        String turnsStr = editTurns.getText().toString();
        String coreAreaStr = editCoreArea.getText().toString();
        String coreLengthStr = editCoreLength.getText().toString();
        String permeabilityStr = editPermeability.getText().toString();

        if (TextUtils.isEmpty(turnsStr) || TextUtils.isEmpty(coreAreaStr) ||
                TextUtils.isEmpty(coreLengthStr) || TextUtils.isEmpty(permeabilityStr)) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        double turns = Double.parseDouble(turnsStr);
        double coreArea = Double.parseDouble(coreAreaStr);
        double coreLength = Double.parseDouble(coreLengthStr);
        double permeability = Double.parseDouble(permeabilityStr);

        if (turns <= 0 || coreArea <= 0 || coreLength <= 0 || permeability <= 0) {
            Toast.makeText(this, "All values must be positive", Toast.LENGTH_SHORT).show();
            return;
        }

        // Calculate inductance: L = (μ₀ × μᵣ × N² × A) / l
        double inductance = (MU_0 * permeability * turns * turns * coreArea) / coreLength;
        double inductanceMh = inductance * 1000; // Convert to mH
        double inductanceUh = inductance * 1000000; // Convert to µH

        StringBuilder result = new StringBuilder();
        result.append("INDUCTANCE CALCULATION RESULTS\n");
        result.append("═══════════════════════════════\n\n");
        result.append("Input Parameters:\n");
        result.append(String.format("Number of Turns (N): %.0f\n", turns));
        result.append(String.format("Core Area (A): %.6f m²\n", coreArea));
        result.append(String.format("Core Length (l): %.3f m\n", coreLength));
        result.append(String.format("Relative Permeability (μᵣ): %.0f\n", permeability));
        result.append(String.format("Permeability of Free Space (μ₀): %.2e H/m\n\n", MU_0));

        result.append("Calculated Inductance:\n");
        result.append(String.format("L = %.6e H\n", inductance));
        result.append(String.format("L = %.3f mH\n", inductanceMh));
        result.append(String.format("L = %.1f µH\n\n", inductanceUh));

        // Additional analysis
        result.append("Core Material Analysis:\n");
        if (permeability == 1) {
            result.append("• Air core inductor\n");
            result.append("• Linear characteristics\n");
            result.append("• No saturation issues\n");
        } else if (permeability <= 100) {
            result.append("• Iron powder core\n");
            result.append("• Good for high frequency\n");
            result.append("• Distributed air gap\n");
        } else if (permeability <= 1000) {
            result.append("• Ferrite core\n");
            result.append("• Good for switching applications\n");
            result.append("• Low core losses\n");
        } else {
            result.append("• High permeability core\n");
            result.append("• Good for low frequency\n");
            result.append("• Watch for saturation\n");
        }

        // Calculate some useful frequencies
        result.append("\nReactance at Common Frequencies:\n");
        double[] frequencies = {50, 60, 1000, 10000, 100000};
        for (double freq : frequencies) {
            double xl = 2 * Math.PI * freq * inductance;
            if (freq < 1000) {
                result.append(String.format("At %.0f Hz: XL = %.2f Ω\n", freq, xl));
            } else {
                result.append(String.format("At %.0f kHz: XL = %.2f Ω\n", freq/1000, xl));
            }
        }

        textResult.setText(result.toString());
    }
    private void calculateInductiveReactance() {
        String inductanceStr = editInductance.getText().toString();
        String frequencyStr = editFrequencyReactance.getText().toString();

        if (TextUtils.isEmpty(inductanceStr) || TextUtils.isEmpty(frequencyStr)) {
            Toast.makeText(this, "Please enter both inductance and frequency", Toast.LENGTH_SHORT).show();
            return;
        }

        double inductanceMh = Double.parseDouble(inductanceStr);
        double frequency = Double.parseDouble(frequencyStr);

        if (inductanceMh <= 0 || frequency <= 0) {
            Toast.makeText(this, "Values must be positive", Toast.LENGTH_SHORT).show();
            return;
        }

        double inductance = inductanceMh / 1000; // Convert mH to H
        double xl = 2 * Math.PI * frequency * inductance;

        StringBuilder result = new StringBuilder();
        result.append("INDUCTIVE REACTANCE RESULTS\n");
        result.append("═══════════════════════════\n\n");
        result.append("Input Parameters:\n");
        result.append(String.format("Inductance: %.3f mH (%.6f H)\n", inductanceMh, inductance));
        result.append(String.format("Frequency: %.2f Hz\n\n", frequency));

        result.append("Calculated Values:\n");
        result.append(String.format("Inductive Reactance (XL): %.2f Ω\n", xl));
        result.append(String.format("Angular Frequency (ω): %.2f rad/s\n\n", 2 * Math.PI * frequency));

        // Calculate reactance at different frequencies
        result.append("Reactance vs Frequency:\n");
        double[] freqMultipliers = {0.1, 0.5, 1, 2, 5, 10};
        for (double mult : freqMultipliers) {
            double testFreq = frequency * mult;
            double testXl = 2 * Math.PI * testFreq * inductance;
            result.append(String.format("At %.1f Hz: XL = %.2f Ω\n", testFreq, testXl));
        }

        // Impedance with different resistances
        result.append("\nImpedance with Series Resistance:\n");
        double[] resistances = {10, 50, 100, 470, 1000};
        for (double r : resistances) {
            double z = Math.sqrt(r * r + xl * xl);
            double phase = Math.toDegrees(Math.atan(xl / r));
            result.append(String.format("R = %.0f Ω: Z = %.2f Ω, φ = %.1f°\n", r, z, phase));
        }

        result.append("\nFrequency Response:\n");
        if (xl < 10) {
            result.append("• Low reactance - passes low frequencies well\n");
        } else if (xl < 100) {
            result.append("• Medium reactance - moderate filtering\n");
        } else {
            result.append("• High reactance - good high frequency blocking\n");
        }

        textResult.setText(result.toString());
    }

    private void calculateEnergyStorage() {
        String inductanceStr = editInductanceEnergy.getText().toString();
        String currentStr = editCurrent.getText().toString();

        if (TextUtils.isEmpty(inductanceStr) || TextUtils.isEmpty(currentStr)) {
            Toast.makeText(this, "Please enter both inductance and current", Toast.LENGTH_SHORT).show();
            return;
        }

        double inductanceMh = Double.parseDouble(inductanceStr);
        double current = Double.parseDouble(currentStr);

        if (inductanceMh <= 0 || current < 0) {
            Toast.makeText(this, "Inductance must be positive, current non-negative", Toast.LENGTH_SHORT).show();
            return;
        }

        double inductance = inductanceMh / 1000; // Convert mH to H
        double energy = 0.5 * inductance * current * current;

        StringBuilder result = new StringBuilder();
        result.append("ENERGY STORAGE RESULTS\n");
        result.append("══════════════════════\n\n");
        result.append("Input Parameters:\n");
        result.append(String.format("Inductance: %.3f mH (%.6f H)\n", inductanceMh, inductance));
        result.append(String.format("Current: %.3f A\n\n", current));

        result.append("Energy Storage:\n");
        result.append(String.format("Energy (E): %.6f J\n", energy));

        if (energy < 1e-6) {
            result.append(String.format("Energy: %.3f µJ\n", energy * 1e6));
        } else if (energy < 1e-3) {
            result.append(String.format("Energy: %.3f mJ\n", energy * 1e3));
        }

        // Energy at different currents
        result.append("\nEnergy vs Current:\n");
        double[] currents = {0.1, 0.5, 1.0, 2.0, 5.0, 10.0};
        for (double i : currents) {
            double e = 0.5 * inductance * i * i;
            if (e < 1e-3) {
                result.append(String.format("At %.1f A: E = %.3f mJ\n", i, e * 1e3));
            } else {
                result.append(String.format("At %.1f A: E = %.3f J\n", i, e));
            }
        }

        // Power calculations (assuming di/dt)
        result.append("\nPower Analysis:\n");
        result.append("Power = L × I × (dI/dt)\n");
        double[] diDt = {1, 10, 100, 1000}; // A/s
        for (double rate : diDt) {
            double power = inductance * current * rate;
            result.append(String.format("At dI/dt = %.0f A/s: P = %.3f W\n", rate, power));
        }

        // Voltage calculations
        result.append("\nVoltage for Current Changes:\n");
        result.append("Voltage = L × (dI/dt)\n");
        for (double rate : diDt) {
            double voltage = inductance * rate;
            result.append(String.format("At dI/dt = %.0f A/s: V = %.3f V\n", rate, voltage));
        }

        result.append("\nKey Points:\n");
        result.append("• Energy is proportional to I²\n");
        result.append("• Doubling current quadruples energy\n");
        result.append("• Energy released when current decreases\n");
        result.append("• Inductor opposes current changes\n");

        textResult.setText(result.toString());
    }

    private void calculateRlCircuit() {
        String resistanceStr = editResistanceRl.getText().toString();
        String inductanceStr = editInductanceRl.getText().toString();

        if (TextUtils.isEmpty(resistanceStr) || TextUtils.isEmpty(inductanceStr)) {
            Toast.makeText(this, "Please enter both resistance and inductance", Toast.LENGTH_SHORT).show();
            return;
        }

        double resistance = Double.parseDouble(resistanceStr);
        double inductanceMh = Double.parseDouble(inductanceStr);

        if (resistance <= 0 || inductanceMh <= 0) {
            Toast.makeText(this, "Values must be positive", Toast.LENGTH_SHORT).show();
            return;
        }

        double inductance = inductanceMh / 1000; // Convert mH to H
        double timeConstant = inductance / resistance;

        StringBuilder result = new StringBuilder();
        result.append("RL CIRCUIT ANALYSIS RESULTS\n");
        result.append("═══════════════════════════\n\n");
        result.append("Circuit Parameters:\n");
        result.append(String.format("Resistance (R): %.2f Ω\n", resistance));
        result.append(String.format("Inductance (L): %.3f mH (%.6f H)\n", inductanceMh, inductance));
        result.append(String.format("Time Constant (τ = L/R): %.6f s\n\n", timeConstant));

        // Convert time constant to more readable units
        if (timeConstant < 1e-6) {
            result.append(String.format("Time Constant: %.3f ns\n", timeConstant * 1e9));
        } else if (timeConstant < 1e-3) {
            result.append(String.format("Time Constant: %.3f µs\n", timeConstant * 1e6));
        } else if (timeConstant < 1) {
            result.append(String.format("Time Constant: %.3f ms\n", timeConstant * 1e3));
        } else {
            result.append(String.format("Time Constant: %.3f s\n", timeConstant));
        }

        // Current growth analysis (assuming 10V applied)
        double appliedVoltage = 10.0;
        double finalCurrent = appliedVoltage / resistance;

        result.append("\nCurrent Growth Analysis (10V applied):\n");
        result.append(String.format("Final Current (V/R): %.3f A\n", finalCurrent));

        double[] timeMultipliers = {0.5, 1, 2, 3, 4, 5};
        for (double mult : timeMultipliers) {
            double time = mult * timeConstant;
            double current = finalCurrent * (1 - Math.exp(-mult));
            double percentage = (1 - Math.exp(-mult)) * 100;

            String timeStr;
            if (timeConstant < 1e-3) {
                timeStr = String.format("%.1f µs", time * 1e6);
            } else if (timeConstant < 1) {
                timeStr = String.format("%.1f ms", time * 1e3);
            } else {
                timeStr = String.format("%.3f s", time);
            }

            result.append(String.format("At %.1fτ (%s): I = %.3f A (%.1f%%)\n",
                    mult, timeStr, current, percentage));
        }

        // Voltage across inductor
        result.append("\nVoltage across Inductor:\n");
        for (double mult : timeMultipliers) {
            double time = mult * timeConstant;
            double voltage = appliedVoltage * Math.exp(-mult);
            result.append(String.format("At %.1fτ: VL = %.3f V\n", mult, voltage));
        }

        // Frequency response
        result.append("\nFrequency Response:\n");
        double[] frequencies = {1, 10, 100, 1000, 10000};
        for (double freq : frequencies) {
            double xl = 2 * Math.PI * freq * inductance;
            double z = Math.sqrt(resistance * resistance + xl * xl);
            double phase = Math.toDegrees(Math.atan(xl / resistance));

            if (freq < 1000) {
                result.append(String.format("At %.0f Hz: Z = %.2f Ω, φ = %.1f°\n", freq, z, phase));
            } else {
                result.append(String.format("At %.1f kHz: Z = %.2f Ω, φ = %.1f°\n", freq/1000, z, phase));
            }
        }

        // Cutoff frequency
        double cutoffFreq = resistance / (2 * Math.PI * inductance);
        result.append(String.format("\nCutoff Frequency (-3dB): %.2f Hz\n", cutoffFreq));

        result.append("\nCircuit Characteristics:\n");
        if (timeConstant < 1e-6) {
            result.append("• Very fast response (< 1µs)\n");
            result.append("• Suitable for high-speed switching\n");
        } else if (timeConstant < 1e-3) {
            result.append("• Fast response (< 1ms)\n");
            result.append("• Good for audio applications\n");
        } else if (timeConstant < 0.1) {
            result.append("• Medium response (< 100ms)\n");
            result.append("• Suitable for control circuits\n");
        } else {
            result.append("• Slow response (> 100ms)\n");
            result.append("• Power supply filtering\n");
        }

        textResult.setText(result.toString());
    }

    private void clearAll() {
        // Clear all input fields
        editTurns.setText("");
        editCoreArea.setText("");
        editCoreLength.setText("");
        editPermeability.setText("");
        editInductance.setText("");
        editFrequencyReactance.setText("");
        editInductanceEnergy.setText("");
        editCurrent.setText("");
        editResistanceRl.setText("");
        editInductanceRl.setText("");

        // Reset result text
        textResult.setText("Inductor calculation results will appear here");

        // Reset to first radio button
        radioGroupInductorType.check(R.id.radio_inductance);

        // Update visibility and formula
        updateVisibility();
        updateFormula();
    }


}