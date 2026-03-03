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

public class CapacitorActivity extends AppCompatActivity {

    private RadioGroup radioGroupCapacitorType;
    private LinearLayout containerCapacitance, containerReactance,
            containerEnergy, containerTimeConstant;

    // Capacitance calculation fields
    private EditText editPlateArea, editDistance, editPermittivity;

    // Reactance fields
    private EditText editCapacitance, editFrequency;

    // Energy fields
    private EditText editCapacitanceEnergy, editVoltage;

    // Time constant fields
    private EditText editResistance, editCapacitanceRc;

    private Button btnCalculate, btnClear;
    private TextView textFormula, textResult;

    // Constants
    private static final double EPSILON_0 = 8.854e-12; // Permittivity of free space (F/m)


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_capacitor);

        initViews();
        setupClickListeners();
        updateFormula();
    }


    private void initViews() {
        // Radio Group
        radioGroupCapacitorType = findViewById(R.id.radio_group_capacitor_type);

        // Containers
        containerCapacitance = findViewById(R.id.container_capacitance);
        containerReactance = findViewById(R.id.container_reactance);
        containerEnergy = findViewById(R.id.container_energy);
        containerTimeConstant = findViewById(R.id.container_time_constant);

        // Capacitance calculation fields
        editPlateArea = findViewById(R.id.edit_plate_area);
        editDistance = findViewById(R.id.edit_distance);
        editPermittivity = findViewById(R.id.edit_permittivity);

        // Reactance fields
        editCapacitance = findViewById(R.id.edit_capacitance);
        editFrequency = findViewById(R.id.edit_frequency);

        // Energy fields
        editCapacitanceEnergy = findViewById(R.id.edit_capacitance_energy);
        editVoltage = findViewById(R.id.edit_voltage);

        // Time constant fields
        editResistance = findViewById(R.id.edit_resistance);
        editCapacitanceRc = findViewById(R.id.edit_capacitance_rc);

        // Buttons and TextViews
        btnCalculate = findViewById(R.id.btn_calculate);
        btnClear = findViewById(R.id.btn_clear);
        textFormula = findViewById(R.id.text_formula);
        textResult = findViewById(R.id.text_result);
    }

    private void setupClickListeners() {
        radioGroupCapacitorType.setOnCheckedChangeListener((group, checkedId) -> {
            updateVisibility();
            updateFormula();
        });

        btnCalculate.setOnClickListener(v -> calculateCapacitor());
        btnClear.setOnClickListener(v -> clearAll());
    }

    private void updateVisibility() {
        int selectedType = radioGroupCapacitorType.getCheckedRadioButtonId();

        // Hide all containers first
        containerCapacitance.setVisibility(LinearLayout.GONE);
        containerReactance.setVisibility(LinearLayout.GONE);
        containerEnergy.setVisibility(LinearLayout.GONE);
        containerTimeConstant.setVisibility(LinearLayout.GONE);

        // Show selected container
        if (selectedType == R.id.radio_capacitance) {
            containerCapacitance.setVisibility(LinearLayout.VISIBLE);
        } else if (selectedType == R.id.radio_reactance) {
            containerReactance.setVisibility(LinearLayout.VISIBLE);
        } else if (selectedType == R.id.radio_energy) {
            containerEnergy.setVisibility(LinearLayout.VISIBLE);
        } else if (selectedType == R.id.radio_time_constant) {
            containerTimeConstant.setVisibility(LinearLayout.VISIBLE);
        }
    }

    private void updateFormula() {
        int selectedType = radioGroupCapacitorType.getCheckedRadioButtonId();
        StringBuilder formula = new StringBuilder();

        formula.append("Capacitor Formulas:\n\n");

        if (selectedType == R.id.radio_capacitance) {
            formula.append("CAPACITANCE CALCULATION\n");
            formula.append("═══════════════════════\n\n");
            formula.append("Parallel Plate Capacitor:\n");
            formula.append("C = (ε₀ × εᵣ × A) / d\n\n");
            formula.append("Where:\n");
            formula.append("• C = Capacitance (F)\n");
            formula.append("• ε₀ = 8.854 × 10⁻¹² F/m (permittivity of free space)\n");
            formula.append("• εᵣ = Relative permittivity of dielectric material\n");
            formula.append("• A = Plate area (m²)\n");
            formula.append("• d = Distance between plates (m)\n\n");
            formula.append("Common Dielectric Materials:\n");
            formula.append("• Air/Vacuum: εᵣ = 1.0\n");
            formula.append("• Paper: εᵣ = 2.0-4.0\n");
            formula.append("• Mica: εᵣ = 5.0-8.0\n");
            formula.append("• Ceramic: εᵣ = 10-10,000\n");
            formula.append("• Tantalum oxide: εᵣ = 25-27\n");
            formula.append("• Aluminum oxide: εᵣ = 8-10\n");

        } else if (selectedType == R.id.radio_reactance) {
            formula.append("CAPACITIVE REACTANCE\n");
            formula.append("════════════════════\n\n");
            formula.append("Capacitive Reactance:\n");
            formula.append("Xc = 1 / (2πfC)\n\n");
            formula.append("Where:\n");
            formula.append("• Xc = Capacitive reactance (Ω)\n");
            formula.append("• f = Frequency (Hz)\n");
            formula.append("• C = Capacitance (F)\n\n");
            formula.append("Impedance in AC Circuit:\n");
            formula.append("Z = √(R² + Xc²)\n\n");
            formula.append("Phase Angle:\n");
            formula.append("φ = -arctan(Xc/R)\n\n");
            formula.append("Key Points:\n");
            formula.append("• Xc decreases with frequency\n");
            formula.append("• At DC (f=0): Xc = ∞ (open circuit)\n");
            formula.append("• Capacitor blocks DC, passes AC\n");
            formula.append("• Current leads voltage by 90°\n");

        } else if (selectedType == R.id.radio_energy) {
            formula.append("ENERGY STORAGE\n");
            formula.append("══════════════\n\n");
            formula.append("Energy Stored in Capacitor:\n");
            formula.append("E = ½CV²\n\n");
            formula.append("Alternative Forms:\n");
            formula.append("E = ½QV = Q²/(2C)\n\n");
            formula.append("Where:\n");
            formula.append("• E = Energy stored (J)\n");
            formula.append("• C = Capacitance (F)\n");
            formula.append("• V = Voltage across capacitor (V)\n");
            formula.append("• Q = Charge stored (C)\n\n");
            formula.append("Charge-Voltage Relationship:\n");
            formula.append("Q = CV\n\n");
            formula.append("Current-Voltage Relationship:\n");
            formula.append("I = C × (dV/dt)\n\n");
            formula.append("Key Characteristics:\n");
            formula.append("• Energy stored in electric field\n");
            formula.append("• Voltage cannot change instantaneously\n");
            formula.append("• Opposes changes in voltage\n");

        } else if (selectedType == R.id.radio_time_constant) {
            formula.append("RC TIME CONSTANT\n");
            formula.append("════════════════\n\n");
            formula.append("Time Constant:\n");
            formula.append("τ = RC\n\n");
            formula.append("Voltage Charging:\n");
            formula.append("vc(t) = V × (1 - e^(-t/τ))\n\n");
            formula.append("Voltage Discharging:\n");
            formula.append("vc(t) = V₀ × e^(-t/τ)\n\n");
            formula.append("Current Charging:\n");
            formula.append("i(t) = (V/R) × e^(-t/τ)\n\n");
            formula.append("Current Discharging:\n");
            formula.append("i(t) = -(V₀/R) × e^(-t/τ)\n\n");
            formula.append("Where:\n");
            formula.append("• τ = Time constant (s)\n");
            formula.append("• R = Resistance (Ω)\n");
            formula.append("• C = Capacitance (F)\n");
            formula.append("• V = Applied voltage (V)\n");
            formula.append("• V₀ = Initial voltage (V)\n\n");
            formula.append("Time Constants:\n");
            formula.append("• 1τ: 63.2% of final value\n");
            formula.append("• 3τ: 95.0% of final value\n");
            formula.append("• 5τ: 99.3% of final value\n");
        }

        textFormula.setText(formula.toString());
    }

    private void calculateCapacitor() {
        int selectedType = radioGroupCapacitorType.getCheckedRadioButtonId();

        try {
            if (selectedType == R.id.radio_capacitance) {
                calculateCapacitance();
            } else if (selectedType == R.id.radio_reactance) {
                calculateReactance();
            } else if (selectedType == R.id.radio_energy) {
                calculateEnergy();
            } else if (selectedType == R.id.radio_time_constant) {
                calculateTimeConstant();
            }
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid numbers", Toast.LENGTH_SHORT).show();
        }
    }

    private void calculateCapacitance() {
        String plateAreaStr = editPlateArea.getText().toString();
        String distanceStr = editDistance.getText().toString();
        String permittivityStr = editPermittivity.getText().toString();

        if (TextUtils.isEmpty(plateAreaStr) || TextUtils.isEmpty(distanceStr) ||
                TextUtils.isEmpty(permittivityStr)) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        double plateArea = Double.parseDouble(plateAreaStr);
        double distance = Double.parseDouble(distanceStr);
        double permittivity = Double.parseDouble(permittivityStr);

        if (plateArea <= 0 || distance <= 0 || permittivity <= 0) {
            Toast.makeText(this, "All values must be positive", Toast.LENGTH_SHORT).show();
            return;
        }

        // Calculate capacitance: C = (ε₀ × εᵣ × A) / d
        double capacitance = (EPSILON_0 * permittivity * plateArea) / distance;
        double capacitanceUf = capacitance * 1e6; // Convert to µF
        double capacitanceNf = capacitance * 1e9; // Convert to nF
        double capacitancePf = capacitance * 1e12; // Convert to pF

        StringBuilder result = new StringBuilder();
        result.append("CAPACITANCE CALCULATION RESULTS\n");
        result.append("═══════════════════════════════\n\n");
        result.append("Input Parameters:\n");
        result.append(String.format("Plate Area (A): %.6f m²\n", plateArea));
        result.append(String.format("Distance (d): %.6f m\n", distance));
        result.append(String.format("Relative Permittivity (εᵣ): %.2f\n", permittivity));
        result.append(String.format("Permittivity of Free Space (ε₀): %.3e F/m\n\n", EPSILON_0));

        result.append("Calculated Capacitance:\n");
        result.append(String.format("C = %.6e F\n", capacitance));

        if (capacitance >= 1e-6) {
            result.append(String.format("C = %.3f µF\n", capacitanceUf));
        } else if (capacitance >= 1e-9) {
            result.append(String.format("C = %.3f nF\n", capacitanceNf));
        } else {
            result.append(String.format("C = %.1f pF\n", capacitancePf));
        }

        // Dielectric analysis
        result.append("\nDielectric Material Analysis:\n");
        if (permittivity == 1) {
            result.append("• Air/Vacuum dielectric\n");
            result.append("• Lowest capacitance, highest breakdown voltage\n");
            result.append("• Temperature stable\n");
        } else if (permittivity <= 4) {
            result.append("• Paper/Plastic dielectric\n");
            result.append("• Good for general purpose applications\n");
            result.append("• Moderate temperature coefficient\n");
        } else if (permittivity <= 10) {
            result.append("• Mica/Glass dielectric\n");
            result.append("• High precision, low loss\n");
            result.append("• Excellent temperature stability\n");
        }else if (permittivity <= 100) {
            result.append("• Ceramic dielectric (Class I)\n");
            result.append("• Good temperature stability\n");
            result.append("• Suitable for timing circuits\n");
        } else {
            result.append("• High-K ceramic dielectric (Class II)\n");
            result.append("• High capacitance density\n");
            result.append("• Voltage and temperature dependent\n");
        }

        // Calculate breakdown voltage estimates
        result.append("\nBreakdown Voltage Estimates:\n");
        double[] fieldStrengths = {1e6, 3e6, 10e6, 30e6}; // V/m for different materials
        String[] materials = {"Air", "Paper", "Mica", "Ceramic"};

        for (int i = 0; i < fieldStrengths.length; i++) {
            double breakdownVoltage = fieldStrengths[i] * distance;
            result.append(String.format("%s: ~%.0f V\n", materials[i], breakdownVoltage));
        }

        // Calculate charge storage at different voltages
        result.append("\nCharge Storage at Different Voltages:\n");
        double[] voltages = {1, 5, 10, 25, 50};
        for (double voltage : voltages) {
            double charge = capacitance * voltage;
            if (charge >= 1e-6) {
                result.append(String.format("At %.0f V: Q = %.3f µC\n", voltage, charge * 1e6));
            } else if (charge >= 1e-9) {
                result.append(String.format("At %.0f V: Q = %.3f nC\n", voltage, charge * 1e9));
            } else {
                result.append(String.format("At %.0f V: Q = %.1f pC\n", voltage, charge * 1e12));
            }
        }

        textResult.setText(result.toString());

    }
    private void calculateReactance() {
        String capacitanceStr = editCapacitance.getText().toString();
        String frequencyStr = editFrequency.getText().toString();

        if (TextUtils.isEmpty(capacitanceStr) || TextUtils.isEmpty(frequencyStr)) {
            Toast.makeText(this, "Please enter both capacitance and frequency", Toast.LENGTH_SHORT).show();
            return;
        }

        double capacitanceUf = Double.parseDouble(capacitanceStr);
        double frequency = Double.parseDouble(frequencyStr);

        if (capacitanceUf <= 0 || frequency <= 0) {
            Toast.makeText(this, "Values must be positive", Toast.LENGTH_SHORT).show();
            return;
        }

        double capacitance = capacitanceUf * 1e-6; // Convert µF to F
        double xc = 1.0 / (2 * Math.PI * frequency * capacitance);

        StringBuilder result = new StringBuilder();
        result.append("CAPACITIVE REACTANCE RESULTS\n");
        result.append("════════════════════════════\n\n");
        result.append("Input Parameters:\n");
        result.append(String.format("Capacitance: %.3f µF (%.6e F)\n", capacitanceUf, capacitance));
        result.append(String.format("Frequency: %.2f Hz\n\n", frequency));

        result.append("Calculated Values:\n");
        result.append(String.format("Capacitive Reactance (Xc): %.2f Ω\n", xc));
        result.append(String.format("Angular Frequency (ω): %.2f rad/s\n\n", 2 * Math.PI * frequency));

        // Calculate reactance at different frequencies
        result.append("Reactance vs Frequency:\n");
        double[] freqMultipliers = {0.1, 0.5, 1, 2, 5, 10};
        for (double mult : freqMultipliers) {
            double testFreq = frequency * mult;
            double testXc = 1.0 / (2 * Math.PI * testFreq * capacitance);

            if (testFreq < 1000) {
                result.append(String.format("At %.1f Hz: Xc = %.2f Ω\n", testFreq, testXc));
            } else if (testFreq < 1000000) {
                result.append(String.format("At %.1f kHz: Xc = %.2f Ω\n", testFreq/1000, testXc));
            } else {
                result.append(String.format("At %.1f MHz: Xc = %.2f Ω\n", testFreq/1000000, testXc));
            }
        }

        // Impedance with different resistances
        result.append("\nImpedance with Series Resistance:\n");
        double[] resistances = {10, 50, 100, 470, 1000};
        for (double r : resistances) {
            double z = Math.sqrt(r * r + xc * xc);
            double phase = -Math.toDegrees(Math.atan(xc / r));
            result.append(String.format("R = %.0f Ω: Z = %.2f Ω, φ = %.1f°\n", r, z, phase));
        }

        // Cutoff frequency analysis
        result.append("\nCutoff Frequencies with Different Resistors:\n");
        for (double r : resistances) {
            double fc = 1.0 / (2 * Math.PI * r * capacitance);
            if (fc < 1000) {
                result.append(String.format("R = %.0f Ω: fc = %.2f Hz\n", r, fc));
            } else if (fc < 1000000) {
                result.append(String.format("R = %.0f Ω: fc = %.2f kHz\n", r, fc/1000));
            } else {
                result.append(String.format("R = %.0f Ω: fc = %.2f MHz\n", r, fc/1000000));
            }
        }

        result.append("\nFrequency Response Characteristics:\n");
        if (xc > 1000) {
            result.append("• High reactance - blocks low frequencies\n");
            result.append("• Good for high-pass filtering\n");
        } else if (xc > 100) {
            result.append("• Medium reactance - moderate filtering\n");
            result.append("• Suitable for coupling applications\n");
        } else {
            result.append("• Low reactance - passes most frequencies\n");
            result.append("• Good for bypass/decoupling\n");
        }

        textResult.setText(result.toString());
    }

    private void calculateEnergy() {
        String capacitanceStr = editCapacitanceEnergy.getText().toString();
        String voltageStr = editVoltage.getText().toString();

        if (TextUtils.isEmpty(capacitanceStr) || TextUtils.isEmpty(voltageStr)) {
            Toast.makeText(this, "Please enter both capacitance and voltage", Toast.LENGTH_SHORT).show();
            return;
        }

        double capacitanceUf = Double.parseDouble(capacitanceStr);
        double voltage = Double.parseDouble(voltageStr);

        if (capacitanceUf <= 0 || voltage < 0) {
            Toast.makeText(this, "Capacitance must be positive, voltage non-negative", Toast.LENGTH_SHORT).show();
            return;
        }

        double capacitance = capacitanceUf * 1e-6; // Convert µF to F
        double energy = 0.5 * capacitance * voltage * voltage;
        double charge = capacitance * voltage;

        StringBuilder result = new StringBuilder();
        result.append("ENERGY STORAGE RESULTS\n");
        result.append("══════════════════════\n\n");
        result.append("Input Parameters:\n");
        result.append(String.format("Capacitance: %.3f µF (%.6e F)\n", capacitanceUf, capacitance));
        result.append(String.format("Voltage: %.3f V\n\n", voltage));

        result.append("Energy Storage:\n");
        result.append(String.format("Energy (E): %.6e J\n", energy));

        if (energy < 1e-9) {
            result.append(String.format("Energy: %.3f nJ\n", energy * 1e9));
        } else if (energy < 1e-6) {
            result.append(String.format("Energy: %.3f µJ\n", energy * 1e6));
        } else if (energy < 1e-3) {
            result.append(String.format("Energy: %.3f mJ\n", energy * 1e3));
        }

        result.append(String.format("\nCharge Stored (Q): %.6e C\n", charge));
        if (charge < 1e-9) {
            result.append(String.format("Charge: %.3f nC\n", charge * 1e9));
        } else if (charge < 1e-6) {
            result.append(String.format("Charge: %.3f µC\n", charge * 1e6));
        } else {
            result.append(String.format("Charge: %.3f mC\n", charge * 1e3));
        }

        // Energy at different voltages
        result.append("\nEnergy vs Voltage:\n");
        double[] voltages = {1, 5, 10, 25, 50, 100};
        for (double v : voltages) {
            double e = 0.5 * capacitance * v * v;
            if (e < 1e-6) {
                result.append(String.format("At %.0f V: E = %.3f µJ\n", v, e * 1e6));
            } else if (e < 1e-3) {
                result.append(String.format("At %.0f V: E = %.3f mJ\n", v, e * 1e3));
            } else {
                result.append(String.format("At %.0f V: E = %.3f J\n", v, e));
            }
        }

        // Current calculations (assuming dV/dt)
        result.append("\nCurrent for Voltage Changes:\n");
        result.append("Current = C × (dV/dt)\n");
        double[] dvDt = {1, 10, 100, 1000, 10000}; // V/s
        for (double rate : dvDt) {
            double current = capacitance * rate;
            if (current < 1e-6) {
                result.append(String.format("At dV/dt = %.0f V/s: I = %.3f µA\n", rate, current * 1e6));
            } else if (current < 1e-3) {
                result.append(String.format("At dV/dt = %.0f V/s: I = %.3f mA\n", rate, current * 1e3));
            } else {
                result.append(String.format("At dV/dt = %.0f V/s: I = %.3f A\n", rate, current));
            }
        }

        // Power calculations
        result.append("\nInstantaneous Power:\n");
        result.append("Power = V × I = V × C × (dV/dt)\n");
        for (double rate : dvDt) {
            double current = capacitance * rate;
            double power = voltage * current;
            if (power < 1e-6) {
                result.append(String.format("At dV/dt = %.0f V/s: P = %.3f µW\n", rate, power * 1e6));
            } else if (power < 1e-3) {
                result.append(String.format("At dV/dt = %.0f V/s: P = %.3f mW\n", rate, power * 1e3));
            } else {
                result.append(String.format("At dV/dt = %.0f V/s: P = %.3f W\n", rate, power));
            }
        }

        result.append("\nKey Points:\n");
        result.append("• Energy is proportional to V²\n");
        result.append("• Doubling voltage quadruples energy\n");
        result.append("• Energy stored in electric field\n");
        result.append("• Capacitor opposes voltage changes\n");

        textResult.setText(result.toString());
    }
    private void calculateTimeConstant() {
        String resistanceStr = editResistance.getText().toString();
        String capacitanceStr = editCapacitanceRc.getText().toString();

        if (TextUtils.isEmpty(resistanceStr) || TextUtils.isEmpty(capacitanceStr)) {
            Toast.makeText(this, "Please enter both resistance and capacitance", Toast.LENGTH_SHORT).show();
            return;
        }

        double resistance = Double.parseDouble(resistanceStr);
        double capacitanceUf = Double.parseDouble(capacitanceStr);

        if (resistance <= 0 || capacitanceUf <= 0) {
            Toast.makeText(this, "Values must be positive", Toast.LENGTH_SHORT).show();
            return;
        }

        double capacitance = capacitanceUf * 1e-6; // Convert µF to F
        double timeConstant = resistance * capacitance;

        StringBuilder result = new StringBuilder();
        result.append("RC TIME CONSTANT RESULTS\n");
        result.append("════════════════════════\n\n");
        result.append("Circuit Parameters:\n");
        result.append(String.format("Resistance (R): %.2f Ω\n", resistance));
        result.append(String.format("Capacitance (C): %.3f µF (%.6e F)\n", capacitanceUf, capacitance));
        result.append(String.format("Time Constant (τ = RC): %.6e s\n\n", timeConstant));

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

        // Voltage charging analysis (assuming 10V applied)
        double appliedVoltage = 10.0;

        result.append("\nVoltage Charging Analysis (10V applied):\n");
        result.append(String.format("Final Voltage: %.1f V\n", appliedVoltage));

        double[] timeMultipliers = {0.5, 1, 2, 3, 4, 5};
        for (double mult : timeMultipliers) {
            double time = mult * timeConstant;
            double voltage = appliedVoltage * (1 - Math.exp(-mult));
            double percentage = (1 - Math.exp(-mult)) * 100;

            String timeStr;
            if (timeConstant < 1e-3) {
                timeStr = String.format("%.1f µs", time * 1e6);
            } else if (timeConstant < 1) {
                timeStr = String.format("%.1f ms", time * 1e3);
            } else {
                timeStr = String.format("%.3f s", time);
            }

            result.append(String.format("At %.1fτ (%s): Vc = %.3f V (%.1f%%)\n",
                    mult, timeStr, voltage, percentage));
        }

        // Current during charging
        result.append("\nCharging Current:\n");
        double initialCurrent = appliedVoltage / resistance;
        result.append(String.format("Initial Current (V/R): %.3f A\n", initialCurrent));

        for (double mult : timeMultipliers) {
            double time = mult * timeConstant;
            double current = initialCurrent * Math.exp(-mult);

            String timeStr;
            if (timeConstant < 1e-3) {
                timeStr = String.format("%.1f µs", time * 1e6);
            } else if (timeConstant < 1) {
                timeStr = String.format("%.1f ms", time * 1e3);
            } else {
                timeStr = String.format("%.3f s", time);
            }

            result.append(String.format("At %.1fτ (%s): I = %.3f A\n", mult, timeStr, current));
        }

        // Discharging analysis (assuming initially charged to 10V)
        result.append("\nDischarging Analysis (from 10V):\n");
        for (double mult : timeMultipliers) {
            double time = mult * timeConstant;
            double voltage = appliedVoltage * Math.exp(-mult);
            double current = -voltage / resistance; // Negative for discharge
            double percentage = Math.exp(-mult) * 100;

            String timeStr;
            if (timeConstant < 1e-3) {
                timeStr = String.format("%.1f µs", time * 1e6);
            } else if (timeConstant < 1) {
                timeStr = String.format("%.1f ms", time * 1e3);
            } else {
                timeStr = String.format("%.3f s", time);
            }

            result.append(String.format("At %.1fτ (%s): Vc = %.3f V (%.1f%%), I = %.3f A\n",
                    mult, timeStr, voltage, percentage, current));
        }

        // Frequency response
        result.append("\nFrequency Response:\n");
        double cutoffFreq = 1.0 / (2 * Math.PI * timeConstant);

        if (cutoffFreq < 1000) {
            result.append(String.format("Cutoff Frequency (-3dB): %.2f Hz\n", cutoffFreq));
        } else if (cutoffFreq < 1000000) {
            result.append(String.format("Cutoff Frequency (-3dB): %.2f kHz\n", cutoffFreq/1000));
        } else {
            result.append(String.format("Cutoff Frequency (-3dB): %.2f MHz\n", cutoffFreq/1000000));
        }

        double[] frequencies = {cutoffFreq/10, cutoffFreq, cutoffFreq*10, cutoffFreq*100};
        String[] freqLabels = {"0.1fc", "fc", "10fc", "100fc"};

        for (int i = 0; i < frequencies.length; i++) {
            double freq = frequencies[i];
            double xc = 1.0 / (2 * Math.PI * freq * capacitance);
            double z = Math.sqrt(resistance * resistance + xc * xc);
            double phase = -Math.toDegrees(Math.atan(xc / resistance));
            double gain = xc / z; // For high-pass filter
            double gainDb = 20 * Math.log10(gain);

            String freqStr;
            if (freq < 1000) {
                freqStr = String.format("%.1f Hz", freq);
            } else if (freq < 1000000) {
                freqStr = String.format("%.1f kHz", freq/1000);
            } else {
                freqStr = String.format("%.1f MHz", freq/1000000);
            }

            result.append(String.format("%s (%s): Z = %.2f Ω, φ = %.1f°, Gain = %.2f dB\n",
                    freqLabels[i], freqStr, z, phase, gainDb));
        }

        // Application analysis
        result.append("\nCircuit Applications:\n");
        if (timeConstant < 1e-6) {
            result.append("• Very fast response (< 1µs)\n");
            result.append("• High-speed digital circuits\n");
            result.append("• RF coupling/decoupling\n");
        } else if (timeConstant < 1e-3) {
            result.append("• Fast response (< 1ms)\n");
            result.append("• Audio coupling circuits\n");
            result.append("• Switching power supplies\n");
        } else if (timeConstant < 0.1) {
            result.append("• Medium response (< 100ms)\n");
            result.append("• Timing circuits\n");
            result.append("• Filter applications\n");
        } else {
            result.append("• Slow response (> 100ms)\n");
            result.append("• Power supply filtering\n");
            result.append("• Long-duration timing\n");
        }

        // Power dissipation during charging
        result.append("\nPower Analysis During Charging:\n");
        double totalEnergy = 0.5 * capacitance * appliedVoltage * appliedVoltage;
        double energyDissipated = totalEnergy; // Equal energy dissipated in resistor

        result.append(String.format("Energy stored in capacitor: %.3e J\n", totalEnergy));
        result.append(String.format("Energy dissipated in resistor: %.3e J\n", energyDissipated));
        result.append(String.format("Total energy from source: %.3e J\n", totalEnergy + energyDissipated));
        result.append("Efficiency: 50% (typical for RC charging)\n");

        // Peak power
        double peakPower = (appliedVoltage * appliedVoltage) / resistance;
        result.append(String.format("Peak power dissipation: %.3f W\n", peakPower));

        textResult.setText(result.toString());
    }
    private void clearAll() {
        // Clear all input fields
        editPlateArea.setText("");
        editDistance.setText("");
        editPermittivity.setText("");
        editCapacitance.setText("");
        editFrequency.setText("");
        editCapacitanceEnergy.setText("");
        editVoltage.setText("");
        editResistance.setText("");
        editCapacitanceRc.setText("");

        // Reset result text
        textResult.setText("Capacitor calculation results will appear here");

        // Reset to first radio button
        radioGroupCapacitorType.check(R.id.radio_capacitance);

        // Update visibility and formula
        updateVisibility();
        updateFormula();
    }

}