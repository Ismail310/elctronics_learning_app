package com.applov.electronica.Activities;

import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.DrawableRes;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.applov.electronica.R;

public class DatasheetDetailsActivity extends AppCompatActivity {

    private Button btnDownloadDatasheet;
    private ImageView componentIcon;
    private TextView componentNameView, descriptionView,specificationsView,  featuresView,
            applicationsView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_datasheet_details);

        // Setup toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowHomeEnabled(true);
        }

        // Get component details from intent
        String componentName = getIntent().getStringExtra("component_name");
        String componentDescription = getIntent().getStringExtra("component_description");
        String componentType = getIntent().getStringExtra("component_type");

        // Set title
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(componentName);
        }

        // Initialize views
        componentIcon = findViewById(R.id.iv_component_icon);
        componentNameView = findViewById(R.id.tv_component_name);
        descriptionView = findViewById(R.id.tv_component_description);
        specificationsView = findViewById(R.id.tv_specifications);
        featuresView = findViewById(R.id.tv_features);
        applicationsView = findViewById(R.id.tv_applications);

        if (componentName == null || componentDescription == null || componentType == null) {
            finish();
            return;
        }

        // Set component name and description
        componentNameView.setText(componentName);
        descriptionView.setText(componentDescription);

        // Set component icon
        componentIcon.setImageResource(getComponentIcon(componentType));

        // Set specifications, features and applications
        specificationsView.setText(getSpecifications(componentType));
        featuresView.setText(getFeatures(componentType));
        applicationsView.setText(getApplications(componentType));

    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }

    @DrawableRes
    private int getComponentIcon(String componentType) {
        switch (componentType) {
            case "microcontroller":
                return R.drawable.ic_component;
            case "regulator":
                return R.drawable.ic_power_calc;
            case "timer":
                return R.drawable.ic_frequency;
            case "sensor":
                return R.drawable.ic_filter;
            default:
                return R.drawable.ic_datashhet;
        }
    }

    private String getSpecifications(String componentType) {
        switch (componentType) {
            case "microcontroller":
                return "• Operating Voltage: 1.8-5.5V\n" +
                        "• Clock Speed: Up to 20MHz\n" +
                        "• Flash Memory: 32KB\n" +
                        "• SRAM: 2KB\n" +
                        "• EEPROM: 1KB\n" +
                        "• I/O Pins: 23";
            case "regulator":
                return "• Input Voltage: 7-35V\n" +
                        "• Output Current: 1A\n" +
                        "• Dropout Voltage: 2V\n" +
                        "• Operating Temperature: 0-125°C\n" +
                        "• Package: TO-220";
            case "timer":
                return "• Supply Voltage: 4.5-16V\n" +
                        "• Output Current: 200mA\n" +
                        "• Timing Range: 1μs to hours\n" +
                        "• Operating Temperature: 0-70°C\n" +
                        "• Package: DIP-8, SOIC-8";
            case "sensor":
                return "• Supply Voltage: 3.3-5V\n" +
                        "• Measurement Range: -40 to 80°C\n" +
                        "• Humidity Range: 20-90% RH\n" +
                        "• Accuracy: ±2°C, ±5% RH\n" +
                        "• Response Time: 2s";
            default:
                return "Specifications not available";
        }
    }

    private String getFeatures(String componentType) {
        switch (componentType) {
            case "microcontroller":
                return "• 8-bit AVR CPU\n" +
                        "• Hardware Multiplier\n" +
                        "• Two 8-bit Timer/Counters\n" +
                        "• One 16-bit Timer/Counter\n" +
                        "• Real Time Counter with Separate Oscillator\n" +
                        "• Six PWM Channels";
            case "regulator":
                return "• Internal Current Limiting\n" +
                        "• Thermal Shutdown Protection\n" +
                        "• Safe Operating Area Protection\n" +
                        "• Internal Short Circuit Current Limiting\n" +
                        "• Output Transistor Safe-Area Compensation";
            case "timer":
                return "• Astable & Monostable Operation\n" +
                        "• Adjustable Duty Cycle\n" +
                        "• Temperature Stability\n" +
                        "• Direct Reset Control\n" +
                        "• TTL Compatible Output";
            case "sensor":
                return "• Digital Output\n" +
                        "• Calibrated Digital Signal\n" +
                        "• Excellent Long-Term Stability\n" +
                        "• Low Power Consumption\n" +
                        "• Long Transmission Distance";
            default:
                return "Features not available";
        }
    }

    private String getApplications(String componentType) {
        switch (componentType) {
            case "microcontroller":
                return "• Embedded Systems\n" +
                        "• Arduino Projects\n" +
                        "• IoT Devices\n" +
                        "• Robotics\n" +
                        "• Home Automation";
            case "regulator":
                return "• Power Supplies\n" +
                        "• Battery Chargers\n" +
                        "• Post Regulators\n" +
                        "• Constant Current Regulators\n" +
                        "• Microcontroller Power Supply";
            case "timer":
                return "• Precision Timing\n" +
                        "• Pulse Generation\n" +
                        "• Sequential Timing\n" +
                        "• Time Delay Generation\n" +
                        "• Pulse Width Modulation";
            case "sensor":
                return "• Weather Stations\n" +
                        "• HVAC Systems\n" +
                        "• Automotive Systems\n" +
                        "• Industrial Control\n" +
                        "• Smart Home Devices";
            default:
                return "Applications not available";
        }
    }
    private void setupClickListeners() {
        btnDownloadDatasheet.setOnClickListener(v -> {
            // In a real app, you would download the actual PDF
            Toast.makeText(this, "Download feature coming soon!", Toast.LENGTH_SHORT).show();

            // Example of opening a web URL for datasheet
            // String url = "https://example.com/datasheets/" + componentName.toLowerCase().replace(" ", "_") + ".pdf";
            // Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
            // startActivity(browserIntent);
        });
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}

