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

public class TransmissionLineActivity extends AppCompatActivity {

    private RadioGroup radioGroupCalculationType;
    private LinearLayout containerCharImpedance, containerReflection, containerVSWR, containerMicrostrip;
    private EditText editL, editC, editR, editG, editZ0, editZL, editVSWRValue;
    private EditText editWidth, editHeight, editThickness, editEr, editFrequency;
    private Button btnCalculate, btnClear;
    private TextView textFormula, textResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_transmission_line);

        initViews();
        setupClickListeners();
        updateVisibility();
        updateFormula();
    }

    private void initViews() {
        radioGroupCalculationType = findViewById(R.id.radio_group_calculation_type);
        containerCharImpedance = findViewById(R.id.container_char_impedance);
        containerReflection = findViewById(R.id.container_reflection);
        containerVSWR = findViewById(R.id.container_vswr);
        containerMicrostrip = findViewById(R.id.container_microstrip);

        editL = findViewById(R.id.edit_inductance);
        editC = findViewById(R.id.edit_capacitance);
        editR = findViewById(R.id.edit_resistance);
        editG = findViewById(R.id.edit_G);
        editZ0 = findViewById(R.id.edit_Z0);
        editZL = findViewById(R.id.edit_ZL);
        editVSWRValue = findViewById(R.id.edit_vswr_value);

        editWidth = findViewById(R.id.edit_width);
        editHeight = findViewById(R.id.edit_height);
        editThickness = findViewById(R.id.edit_thickness);
        editEr = findViewById(R.id.edit_er);
        editFrequency = findViewById(R.id.edit_frequency);

        btnCalculate = findViewById(R.id.btn_calculate);
        btnClear = findViewById(R.id.btn_clear);
        textFormula = findViewById(R.id.text_formula);
        textResult = findViewById(R.id.text_result);
    }

    private void setupClickListeners() {
        radioGroupCalculationType.setOnCheckedChangeListener((group, checkedId) -> {
            updateVisibility();
            updateFormula();
        });

        btnCalculate.setOnClickListener(v -> calculateTransmissionLine());
        btnClear.setOnClickListener(v -> clearAll());
    }

    private void updateVisibility() {
        int selectedType = radioGroupCalculationType.getCheckedRadioButtonId();

        // Hide all containers first
        containerCharImpedance.setVisibility(View.GONE);
        containerReflection.setVisibility(View.GONE);
        containerVSWR.setVisibility(View.GONE);
        containerMicrostrip.setVisibility(View.GONE);

        // Show relevant container
        if (selectedType == R.id.radio_char_impedance) {
            containerCharImpedance.setVisibility(View.VISIBLE);
        } else if (selectedType == R.id.radio_reflection) {
            containerReflection.setVisibility(View.VISIBLE);
        } else if (selectedType == R.id.radio_vswr) {
            containerVSWR.setVisibility(View.VISIBLE);
        } else if (selectedType == R.id.radio_microstrip) {
            containerMicrostrip.setVisibility(View.VISIBLE);
        }
    }

    private void updateFormula() {
        int selectedType = radioGroupCalculationType.getCheckedRadioButtonId();
        String formula = "";

        if (selectedType == R.id.radio_char_impedance) {
            formula = "Characteristic Impedance:\n\n" +
                    "For lossless line:\n" +
                    "Z₀ = √(L/C)\n\n" +
                    "For lossy line:\n" +
                    "Z₀ = √((R + jωL)/(G + jωC))\n\n" +
                    "Where:\n" +
                    "L = Inductance per unit length (H/m)\n" +
                    "C = Capacitance per unit length (F/m)\n" +
                    "R = Resistance per unit length (Ω/m)\n" +
                    "G = Conductance per unit length (S/m)\n\n" +
                    "Common values:\n" +
                    "• Coaxial cable: 50Ω, 75Ω\n" +
                    "• Twisted pair: 100Ω, 120Ω\n" +
                    "• PCB traces: 50Ω, 100Ω";

        } else if (selectedType == R.id.radio_reflection) {
            formula = "Reflection Coefficient:\n\n" +
                    "Γ = (ZL - Z₀)/(ZL + Z₀)\n\n" +
                    "Where:\n" +
                    "ZL = Load impedance\n" +
                    "Z₀ = Characteristic impedance\n\n" +
                    "Magnitude: |Γ| = |ZL - Z₀|/|ZL + Z₀|\n" +
                    "Phase: ∠Γ = ∠(ZL - Z₀) - ∠(ZL + Z₀)\n\n" +
                    "Special cases:\n" +
                    "• Open circuit (ZL = ∞): Γ = +1\n" +
                    "• Short circuit (ZL = 0): Γ = -1\n" +
                    "• Matched load (ZL = Z₀): Γ = 0\n\n" +
                    "Return Loss: RL = -20log₁₀|Γ| dB";

        } else if (selectedType == R.id.radio_vswr) {
            formula = "Voltage Standing Wave Ratio:\n\n" +
                    "VSWR = (1 + |Γ|)/(1 - |Γ|)\n\n" +
                    "Or from impedances:\n" +
                    "VSWR = ZL/Z₀ (if ZL > Z₀)\n" +
                    "VSWR = Z₀/ZL (if ZL < Z₀)\n\n" +
                    "Relationships:\n" +
                    "Γ = (VSWR - 1)/(VSWR + 1)\n" +
                    "Return Loss = 20log₁₀((VSWR + 1)/(VSWR - 1))\n\n" +
                    "Power calculations:\n" +
                    "Reflected Power = |Γ|² × Forward Power\n" +
                    "Transmitted Power = (1 - |Γ|²) × Forward Power\n\n" +
                    "VSWR ranges:\n" +
                    "• Perfect match: VSWR = 1:1\n" +
                    "• Good match: VSWR < 2:1\n" +
                    "• Poor match: VSWR > 3:1";

        } else if (selectedType == R.id.radio_microstrip) {
            formula = "Microstrip Line Calculator:\n\n" +
                    "Characteristic Impedance:\n" +
                    "Z₀ = (η₀/2π√εᵣₑff) × ln(8h/w + w/4h)\n\n" +
                    "For w/h < 1:\n" +
                    "Z₀ = (60/√εᵣₑff) × ln(8h/w + w/4h)\n\n" +
                    "For w/h > 1:\n" +
                    "Z₀ = (120π/√εᵣₑff) × [w/h + 1.393 + 0.667×ln(w/h + 1.444)]⁻¹\n\n" +
                    "Effective dielectric constant:\n" +
                    "εᵣₑff = (εᵣ + 1)/2 + (εᵣ - 1)/2 × [1 + 12h/w]⁻¹/²\n\n" +
                    "Where:\n" +
                    "w = trace width\n" +
                    "h = substrate height\n" +
                    "εᵣ = relative permittivity\n" +
                    "t = conductor thickness\n\n" +
                    "Common substrates:\n" +
                    "• FR4: εᵣ = 4.3-4.7\n" +
                    "• Rogers 4003: εᵣ = 3.38\n" +
                    "• Alumina: εᵣ = 9.8";
        }
        textFormula.setText(formula);
    }

    private void calculateTransmissionLine() {
        int selectedType = radioGroupCalculationType.getCheckedRadioButtonId();

        if (selectedType == R.id.radio_char_impedance) {
            calculateCharacteristicImpedance();
        } else if (selectedType == R.id.radio_reflection) {
            calculateReflectionCoefficient();
        } else if (selectedType == R.id.radio_vswr) {
            calculateVSWR();
        } else if (selectedType == R.id.radio_microstrip) {
            calculateMicrostrip();
        }
    }

    private void calculateCharacteristicImpedance() {
        String lStr = editL.getText().toString();
        String cStr = editC.getText().toString();
        String rStr = editR.getText().toString();
        String gStr = editG.getText().toString();

        if (TextUtils.isEmpty(lStr) || TextUtils.isEmpty(cStr)) {
            Toast.makeText(this, "Please enter L and C values", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double L = Double.parseDouble(lStr) * 1e-9; // Convert nH/m to H/m
            double C = Double.parseDouble(cStr) * 1e-12; // Convert pF/m to F/m
            double R = TextUtils.isEmpty(rStr) ? 0 : Double.parseDouble(rStr);
            double G = TextUtils.isEmpty(gStr) ? 0 : Double.parseDouble(gStr) * 1e-6; // Convert µS/m to S/m

            StringBuilder result = new StringBuilder();
            result.append("Characteristic Impedance Results:\n\n");
            result.append(String.format("Inductance L: %.2f nH/m\n", L * 1e9));
            result.append(String.format("Capacitance C: %.2f pF/m\n", C * 1e12));
            result.append(String.format("Resistance R: %.2f Ω/m\n", R));
            result.append(String.format("Conductance G: %.2f µS/m\n", G * 1e6));

            // Lossless case
            double Z0_lossless = Math.sqrt(L / C);
            result.append("\nLossless Line Analysis:\n");
            result.append(String.format("Z₀ = √(L/C) = %.2f Ω\n", Z0_lossless));

            // Propagation velocity
            double v = 1.0 / Math.sqrt(L * C);
            double c = 3e8; // Speed of light
            result.append(String.format("Propagation velocity: %.2e m/s\n", v));
            result.append(String.format("Velocity factor: %.3f\n", v / c));

            // Lossy line analysis (at different frequencies)
            if (R > 0 || G > 0) {
                result.append("\nLossy Line Analysis:\n");
                double[] frequencies = {1e6, 10e6, 100e6, 1e9, 10e9}; // 1MHz to 10GHz

                for (double freq : frequencies) {
                    double omega = 2 * Math.PI * freq;

                    // Complex impedance calculation
                    double realNum = R;
                    double imagNum = omega * L;
                    double realDen = G;
                    double imagDen = omega * C;

                    // Z = (R + jωL)/(G + jωC)
                    double numMag = Math.sqrt(realNum * realNum + imagNum * imagNum);
                    double denMag = Math.sqrt(realDen * realDen + imagDen * imagDen);
                    double Z0_magnitude = Math.sqrt(numMag / denMag);

                    // Phase calculation
                    double numPhase = Math.atan2(imagNum, realNum);
                    double denPhase = Math.atan2(imagDen, realDen);
                    double Z0_phase = (numPhase - denPhase) / 2;

                    result.append(String.format("At %.0f MHz: |Z₀| = %.2f Ω, ∠Z₀ = %.1f°\n",
                            freq / 1e6, Z0_magnitude, Math.toDegrees(Z0_phase)));
                }
            }

            // Attenuation calculation
            if (R > 0 || G > 0) {
                result.append("\nAttenuation Analysis:\n");
                double alpha_conductor = R / (2 * Z0_lossless); // Conductor loss
                double alpha_dielectric = G * Z0_lossless / 2; // Dielectric loss
                double alpha_total = alpha_conductor + alpha_dielectric;

                result.append(String.format("Conductor loss: %.6f Np/m (%.3f dB/m)\n",
                        alpha_conductor, alpha_conductor * 8.686));
                result.append(String.format("Dielectric loss: %.6f Np/m (%.3f dB/m)\n",
                        alpha_dielectric, alpha_dielectric * 8.686));
                result.append(String.format("Total attenuation: %.6f Np/m (%.3f dB/m)\n",
                        alpha_total, alpha_total * 8.686));
            }

            textResult.setText(result.toString());

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid numbers", Toast.LENGTH_SHORT).show();
        }
    }

    private void calculateReflectionCoefficient() {
        String z0Str = editZ0.getText().toString();
        String zlStr = editZL.getText().toString();

        if (TextUtils.isEmpty(z0Str) || TextUtils.isEmpty(zlStr)) {
            Toast.makeText(this, "Please enter Z₀ and ZL values", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double Z0 = Double.parseDouble(z0Str);
            String[] zlParts = zlStr.split("[+j]");
            double ZL_real = Double.parseDouble(zlParts[0]);
            double ZL_imag = zlParts.length > 1 ? Double.parseDouble(zlParts[1]) : 0;

            StringBuilder result = new StringBuilder();
            result.append("Reflection Coefficient Results:\n\n");
            result.append(String.format("Characteristic Impedance Z₀: %.2f Ω\n", Z0));
            result.append(String.format("Load Impedance ZL: %.2f", ZL_real));
            if (ZL_imag != 0) {
                result.append(String.format(" %+.2fj Ω\n", ZL_imag));
            } else {
                result.append(" Ω\n");
            }

            // Calculate reflection coefficient
            double numerator_real = ZL_real - Z0;
            double numerator_imag = ZL_imag;
            double denominator_real = ZL_real + Z0;
            double denominator_imag = ZL_imag;

            // Complex division: (a+jb)/(c+jd) = [(ac+bd) + j(bc-ad)]/(c²+d²)
            double denom_mag_sq = denominator_real * denominator_real + denominator_imag * denominator_imag;
            double gamma_real = (numerator_real * denominator_real + numerator_imag * denominator_imag) / denom_mag_sq;
            double gamma_imag = (numerator_imag * denominator_real - numerator_real * denominator_imag) / denom_mag_sq;

            double gamma_magnitude = Math.sqrt(gamma_real * gamma_real + gamma_imag * gamma_imag);
            double gamma_phase = Math.atan2(gamma_imag, gamma_real);

            result.append("\nReflection Coefficient:\n");
            result.append(String.format("Γ = %.4f %+.4fj\n", gamma_real, gamma_imag));
            result.append(String.format("|Γ| = %.4f\n", gamma_magnitude));
            result.append(String.format("∠Γ = %.2f° (%.4f rad)\n", Math.toDegrees(gamma_phase), gamma_phase));

            // Return loss
            double return_loss = -20 * Math.log10(gamma_magnitude);
            result.append(String.format("Return Loss: %.2f dB\n", return_loss));

            // VSWR
            double vswr = (1 + gamma_magnitude) / (1 - gamma_magnitude);
            result.append(String.format("VSWR: %.2f:1\n", vswr));

            // Power calculations
            double reflected_power_ratio = gamma_magnitude * gamma_magnitude;
            double transmitted_power_ratio = 1 - reflected_power_ratio;

            result.append("\nPower Analysis:\n");
            result.append(String.format("Reflected Power: %.1f%% (%.2f dB)\n",
                    reflected_power_ratio * 100, 10 * Math.log10(reflected_power_ratio)));
            result.append(String.format("Transmitted Power: %.1f%% (%.2f dB)\n",
                    transmitted_power_ratio * 100, 10 * Math.log10(transmitted_power_ratio)));

            // Mismatch loss
            double mismatch_loss = -10 * Math.log10(transmitted_power_ratio);
            result.append(String.format("Mismatch Loss: %.2f dB\n", mismatch_loss));

            // Special cases
            result.append("\nLoad Analysis:\n");
            if (Math.abs(gamma_magnitude) < 0.001) {
                result.append("Perfect match - no reflections\n");
            } else if (Math.abs(gamma_magnitude - 1) < 0.001) {
                if (Math.abs(ZL_real) < 0.001 && Math.abs(ZL_imag) < 0.001) {
                    result.append("Short circuit load\n");
                } else {
                    result.append("Open circuit or very high impedance load\n");
                }
            } else if (ZL_imag == 0) {
                result.append("Resistive load\n");
                if (ZL_real > Z0) {
                    result.append("Load impedance higher than line impedance\n");
                } else {
                    result.append("Load impedance lower than line impedance\n");
                }
            } else {
                result.append("Complex load with reactive component\n");
                if (ZL_imag > 0) {
                    result.append("Inductive load\n");
                } else {
                    result.append("Capacitive load\n");
                }
            }

            textResult.setText(result.toString());

        } catch (NumberFormatException | ArrayIndexOutOfBoundsException e) {
            Toast.makeText(this, "Please enter valid impedance values (format: real+jimag)", Toast.LENGTH_SHORT).show();
        }
    }
    private void calculateVSWR() {
        String vswr_str = editVSWRValue.getText().toString();
        String z0_str = editZ0.getText().toString();

        if (TextUtils.isEmpty(vswr_str)) {
            Toast.makeText(this, "Please enter VSWR value", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double vswr = Double.parseDouble(vswr_str);
            double z0 = TextUtils.isEmpty(z0_str) ? 50.0 : Double.parseDouble(z0_str);

            if (vswr < 1.0) {
                Toast.makeText(this, "VSWR must be ≥ 1.0", Toast.LENGTH_SHORT).show();
                return;
            }

            StringBuilder result = new StringBuilder();
            result.append("VSWR Analysis Results:\n\n");
            result.append(String.format("VSWR: %.2f:1\n", vswr));
            result.append(String.format("Reference Impedance: %.2f Ω\n", z0));

            // Calculate reflection coefficient
            double gamma = (vswr - 1) / (vswr + 1);
            result.append(String.format("\nReflection Coefficient: %.4f\n", gamma));

            // Return loss
            double return_loss = 20 * Math.log10((vswr + 1) / (vswr - 1));
            result.append(String.format("Return Loss: %.2f dB\n", return_loss));

            // Power calculations
            double reflected_power = gamma * gamma;
            double transmitted_power = 1 - reflected_power;
            double mismatch_loss = -10 * Math.log10(transmitted_power);

            result.append("\nPower Analysis:\n");
            result.append(String.format("Reflected Power: %.1f%% (%.2f dB)\n",
                    reflected_power * 100, 10 * Math.log10(reflected_power)));
            result.append(String.format("Transmitted Power: %.1f%% (%.2f dB)\n",
                    transmitted_power * 100, 10 * Math.log10(transmitted_power)));
            result.append(String.format("Mismatch Loss: %.2f dB\n", mismatch_loss));

            // Impedance range
            double z_max = z0 * vswr;
            double z_min = z0 / vswr;
            result.append("\nImpedance Range:\n");
            result.append(String.format("Maximum Impedance: %.2f Ω\n", z_max));
            result.append(String.format("Minimum Impedance: %.2f Ω\n", z_min));

            // Quality assessment
            result.append("\nMatch Quality:\n");
            if (vswr <= 1.2) {
                result.append("Excellent match\n");
            } else if (vswr <= 1.5) {
                result.append("Very good match\n");
            } else if (vswr <= 2.0) {
                result.append("Good match\n");
            } else if (vswr <= 3.0) {
                result.append("Acceptable match\n");
            } else {
                result.append("Poor match - improvement needed\n");
            }

            // Frequency effects
            result.append("\nFrequency Considerations:\n");
            result.append("• VSWR typically varies with frequency\n");
            result.append("• Measure across entire operating bandwidth\n");
            result.append("• Consider temperature effects on components\n");

            // Applications
            result.append("\nTypical Applications:\n");
            result.append("• Antenna systems: VSWR < 2:1\n");
            result.append("• RF amplifiers: VSWR < 1.5:1\n");
            result.append("• Precision measurements: VSWR < 1.2:1\n");

            textResult.setText(result.toString());

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid numbers", Toast.LENGTH_SHORT).show();
        }
    }

    private void calculateMicrostrip() {
        String widthStr = editWidth.getText().toString();
        String heightStr = editHeight.getText().toString();
        String thicknessStr = editThickness.getText().toString();
        String erStr = editEr.getText().toString();
        String freqStr = editFrequency.getText().toString();

        if (TextUtils.isEmpty(widthStr) || TextUtils.isEmpty(heightStr) || TextUtils.isEmpty(erStr)) {
            Toast.makeText(this, "Please enter width, height, and εr values", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double width = Double.parseDouble(widthStr) * 1e-3; // Convert mm to m
            double height = Double.parseDouble(heightStr) * 1e-3; // Convert mm to m
            double thickness = TextUtils.isEmpty(thicknessStr) ? 35e-6 : Double.parseDouble(thicknessStr) * 1e-6; // Convert µm to m
            double er = Double.parseDouble(erStr);
            double frequency = TextUtils.isEmpty(freqStr) ? 1e9 : Double.parseDouble(freqStr) * 1e6; // Convert MHz to Hz

            double w_h_ratio = width / height;

            StringBuilder result = new StringBuilder();
            result.append("Microstrip Line Results:\n\n");
            result.append(String.format("Trace Width (w): %.2f mm\n", width * 1000));
            result.append(String.format("Substrate Height (h): %.2f mm\n", height * 1000));
            result.append(String.format("Conductor Thickness (t): %.1f µm\n", thickness * 1e6));
            result.append(String.format("Relative Permittivity (εr): %.2f\n", er));
            result.append(String.format("Frequency: %.1f MHz\n", frequency / 1e6));
            result.append(String.format("Width/Height Ratio: %.3f\n", w_h_ratio));

            // Calculate effective dielectric constant
            double er_eff;
            if (w_h_ratio < 1) {
                er_eff = (er + 1) / 2 + (er - 1) / 2 * Math.pow(1 + 12 / w_h_ratio, -0.5);
            } else {
                er_eff = (er + 1) / 2 + (er - 1) / 2 * Math.pow(1 + 12 / w_h_ratio, -0.5) +
                        (er - 1) / 2 * 0.04 * Math.pow(1 - w_h_ratio, 2);
            }

            // Calculate characteristic impedance
            double Z0;
            if (w_h_ratio < 1) {
                Z0 = 60 / Math.sqrt(er_eff) * Math.log(8 / w_h_ratio + w_h_ratio / 4);
            } else {
                Z0 = 120 * Math.PI / Math.sqrt(er_eff) / (w_h_ratio + 1.393 + 0.667 * Math.log(w_h_ratio + 1.444));
            }

            result.append("\nCalculated Parameters:\n");
            result.append(String.format("Effective εr: %.3f\n", er_eff));
            result.append(String.format("Characteristic Impedance: %.2f Ω\n", Z0));

            // Propagation parameters
            double c = 3e8; // Speed of light
            double v_phase = c / Math.sqrt(er_eff);
            double wavelength = v_phase / frequency;

            result.append(String.format("Phase Velocity: %.2e m/s\n", v_phase));
            result.append(String.format("Velocity Factor: %.3f\n", v_phase / c));
            result.append(String.format("Wavelength: %.2f mm\n", wavelength * 1000));
            result.append(String.format("Quarter Wave Length: %.2f mm\n", wavelength * 250));

            // Frequency dispersion
            double er_eff_dc = er_eff;
            double P1 = 0.27488 + (0.6315 + 0.525 / Math.pow(1 + 0.0157 * frequency / 1e9, 20)) * w_h_ratio
                    - 0.065683 * Math.exp(-8.7513 * w_h_ratio);
            double P2 = 0.33622 * (1 - Math.exp(-0.03442 * er));
            double P3 = 0.0363 * Math.exp(-4.6 * w_h_ratio) * (1 - Math.exp(-Math.pow(frequency / 3.87e9, 4.97)));
            double P4 = 1 + 2.751 * (1 - Math.exp(-Math.pow(er / 15.916, 8)));

            double er_eff_f = er - (er - er_eff_dc) / (1 + P1 * Math.pow(frequency / 1e9, P2) + P3 * P4);
            double Z0_f = Z0 * Math.sqrt(er_eff_dc / er_eff_f);

            result.append("\nFrequency Effects:\n");
            result.append(String.format("εr_eff at DC: %.3f\n", er_eff_dc));
            result.append(String.format("εr_eff at %.1f MHz: %.3f\n", frequency / 1e6, er_eff_f));
            result.append(String.format("Z₀ at %.1f MHz: %.2f Ω\n", frequency / 1e6, Z0_f));

            // Loss calculations
            double Rs = Math.sqrt(Math.PI * frequency * 4e-7 * Math.PI * 5.8e7); // Surface resistance for copper
            double alpha_c = Rs / (Z0 * width) * (1 + thickness / width * (1 + 1.25 / Math.PI * Math.log(2 * height / thickness)));
            double tan_delta = 0.02; // Typical loss tangent for FR4
            double alpha_d = Math.PI * frequency / c * Math.sqrt(er_eff) * (er * (er_eff - 1)) / (2 * (er - 1)) * tan_delta;

            result.append("\nLoss Analysis:\n");
            result.append(String.format("Surface Resistance: %.3f mΩ\n", Rs * 1000));
            result.append(String.format("Conductor Loss: %.3f dB/m\n", alpha_c * 8.686));
            result.append(String.format("Dielectric Loss: %.3f dB/m\n", alpha_d * 8.686));
            result.append(String.format("Total Loss: %.3f dB/m\n", (alpha_c + alpha_d) * 8.686));

            // Design recommendations
            result.append("\nDesign Recommendations:\n");
            if (Z0 < 45) {
                result.append("• Impedance too low - reduce width or increase height\n");
            } else if (Z0 > 55) {
                result.append("• Impedance too high - increase width or reduce height\n");
            } else {
                result.append("• Impedance within 50Ω ±10% tolerance\n");
            }

            if (w_h_ratio < 0.1) {
                result.append("• Very narrow trace - manufacturing challenges\n");
            } else if (w_h_ratio > 3) {
                result.append("• Very wide trace - consider coplanar waveguide\n");
            }

            // Manufacturing tolerances
            result.append("\nTolerance Analysis:\n");
            double dZ_dw = -Z0 / width * (w_h_ratio < 1 ? 1 / (8 + w_h_ratio) : 1 / (w_h_ratio + 1.393));
            double width_tol = 0.025e-3; // ±25µm typical PCB tolerance
            double Z0_tolerance = Math.abs(dZ_dw * width_tol);

            result.append(String.format("Width tolerance: ±%.0f µm\n", width_tol * 1e6));
            result.append(String.format("Impedance tolerance: ±%.2f Ω\n", Z0_tolerance));
            result.append(String.format("Impedance variation: ±%.1f%%\n", Z0_tolerance / Z0 * 100));

            textResult.setText(result.toString());

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid numbers", Toast.LENGTH_SHORT).show();
        }
    }

    private void clearAll() {
        editL.setText("");
        editC.setText("");
        editR.setText("");
        editG.setText("");
        editZ0.setText("");
        editZL.setText("");
        editVSWRValue.setText("");
        editWidth.setText("");
        editHeight.setText("");
        editThickness.setText("");
        editEr.setText("");
        editFrequency.setText("");
        textResult.setText("Transmission line calculation results will appear here");
        radioGroupCalculationType.check(R.id.radio_char_impedance);
        updateVisibility();
        updateFormula();
    }


}