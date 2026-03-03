package com.applov.electronica.Activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.applov.electronica.Adapters.PinDetailAdapter;
import com.applov.electronica.Models.PinDetail;
import com.applov.electronica.R;

import java.util.ArrayList;
import java.util.List;

public class PinoutsDetailsActivity extends AppCompatActivity {

    private ImageView ivPinoutIcon, ivPinoutDiagram;
    private TextView tvPinoutName, tvPinoutDescription, tvUsageNotes;
    private RecyclerView rvPinDetails;
    private PinDetailAdapter pinDetailAdapter;
    private Toolbar toolbar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_pinouts_details);

        toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        initViews();
        loadDataFromIntent();
    }


    private void initViews() {
        ivPinoutIcon = findViewById(R.id.iv_pinout_icon);
        ivPinoutDiagram = findViewById(R.id.iv_pinout_diagram);
        tvPinoutName = findViewById(R.id.tv_pinout_name);
        tvPinoutDescription = findViewById(R.id.tv_pinout_description);
        tvUsageNotes = findViewById(R.id.tv_usage_notes);
        rvPinDetails = findViewById(R.id.rv_pin_details);

        rvPinDetails.setLayoutManager(new LinearLayoutManager(this));
    }

    private void loadDataFromIntent() {
        Intent intent = getIntent();
        String name = intent.getStringExtra("pinout_name");
        String description = intent.getStringExtra("pinout_description");
        int iconResId = intent.getIntExtra("pinout_icon", R.drawable.ic_premium);

        tvPinoutName.setText(name);
        tvPinoutDescription.setText(description);
        ivPinoutIcon.setImageResource(iconResId);
        getSupportActionBar().setTitle(name);

        loadPinoutDetails(name);
        loadPinoutDiagram(name);
        loadUsageNotes(name);
    }

    private void loadPinoutDetails(String pinoutName) {
        List<PinDetail> pinDetails = new ArrayList<>();

        switch (pinoutName) {
            case "USB Connector":
                pinDetails.add(new PinDetail(1, "VCC", "Power +5V", "5V"));
                pinDetails.add(new PinDetail(2, "D-", "Data Negative", "Data"));
                pinDetails.add(new PinDetail(3, "D+", "Data Positive", "Data"));
                pinDetails.add(new PinDetail(4, "GND", "Ground", "0V"));
                break;
            case "VGA Connector":
                pinDetails.add(new PinDetail(1, "RED", "Red Video", "0.7V"));
                pinDetails.add(new PinDetail(2, "GREEN", "Green Video", "0.7V"));
                pinDetails.add(new PinDetail(3, "BLUE", "Blue Video", "0.7V"));
                pinDetails.add(new PinDetail(4, "ID2", "Monitor ID bit 2", "Data"));
                pinDetails.add(new PinDetail(5, "GND", "Ground", "0V"));
                pinDetails.add(new PinDetail(6, "R_GND", "Red Ground", "0V"));
                pinDetails.add(new PinDetail(7, "G_GND", "Green Ground", "0V"));
                pinDetails.add(new PinDetail(8, "B_GND", "Blue Ground", "0V"));
                pinDetails.add(new PinDetail(9, "PWR", "Key/PWR", "5V"));
                pinDetails.add(new PinDetail(10, "SYNC_GND", "Sync Ground", "0V"));
                pinDetails.add(new PinDetail(11, "ID0", "Monitor ID bit 0", "Data"));
                pinDetails.add(new PinDetail(12, "ID1", "Monitor ID bit 1", "Data"));
                pinDetails.add(new PinDetail(13, "H_SYNC", "Horizontal Sync", "TTL"));
                pinDetails.add(new PinDetail(14, "V_SYNC", "Vertical Sync", "TTL"));
                pinDetails.add(new PinDetail(15, "ID3", "Monitor ID bit 3", "Data"));
                break;
            case "HDMI Connector":
                pinDetails.add(new PinDetail(1, "TMDS_D2+", "TMDS Data2+", "Data"));
                pinDetails.add(new PinDetail(2, "TMDS_D2_S", "TMDS Data2 Shield", "Shield"));
                pinDetails.add(new PinDetail(3, "TMDS_D2-", "TMDS Data2-", "Data"));
                pinDetails.add(new PinDetail(4, "TMDS_D1+", "TMDS Data1+", "Data"));
                pinDetails.add(new PinDetail(5, "TMDS_D1_S", "TMDS Data1 Shield", "Shield"));
                pinDetails.add(new PinDetail(6, "TMDS_D1-", "TMDS Data1-", "Data"));
                pinDetails.add(new PinDetail(7, "TMDS_D0+", "TMDS Data0+", "Data"));
                pinDetails.add(new PinDetail(8, "TMDS_D0_S", "TMDS Data0 Shield", "Shield"));
                pinDetails.add(new PinDetail(9, "TMDS_D0-", "TMDS Data0-", "Data"));
                pinDetails.add(new PinDetail(10, "TMDS_CK+", "TMDS Clock+", "Clock"));
                break;
            case "Ethernet RJ45":
                pinDetails.add(new PinDetail(1, "TX+", "Transmit Data+", "Data"));
                pinDetails.add(new PinDetail(2, "TX-", "Transmit Data-", "Data"));
                pinDetails.add(new PinDetail(3, "RX+", "Receive Data+", "Data"));
                pinDetails.add(new PinDetail(4, "NC", "Not Connected", "NC"));
                pinDetails.add(new PinDetail(5, "NC", "Not Connected", "NC"));
                pinDetails.add(new PinDetail(6, "RX-", "Receive Data-", "Data"));
                pinDetails.add(new PinDetail(7, "NC", "Not Connected", "NC"));
                pinDetails.add(new PinDetail(8, "NC", "Not Connected", "NC"));
                break;
            default:
                pinDetails.add(new PinDetail(1, "Pin 1", "Function description", "Voltage"));
        }

        pinDetailAdapter = new PinDetailAdapter(pinDetails);
        rvPinDetails.setAdapter(pinDetailAdapter);
    }

    private void loadPinoutDiagram(String pinoutName) {
//        int diagramResId = R.drawable.ic_pinout_placeholder;
        int diagramResId = R.drawable.ic_premium;
//        int diagramResId = R.drawable.ic_pinout_placeholder;

        switch (pinoutName) {
            case "USB Connector":
//                diagramResId = R.drawable.usb_pinout_diagram;
                diagramResId = R.drawable.ic_calculator;
                break;
            case "VGA Connector":
//                diagramResId = R.drawable.vga_pinout_diagram;
                diagramResId = R.drawable.ic_voltage_divider;
                break;
            case "HDMI Connector":
//                diagramResId = R.drawable.hdmi_pinout_diagram;
                diagramResId = R.drawable.ic_current_divider;
                break;
            case "Ethernet RJ45":
//                diagramResId = R.drawable.ethernet_pinout_diagram;
                diagramResId = R.drawable.ic_led_resistor;
                break;
        }

        ivPinoutDiagram.setImageResource(diagramResId);
    }

    private void loadUsageNotes(String pinoutName) {
        String notes = "";

        switch (pinoutName) {
            case "USB Connector":
                notes = "• USB (Universal Serial Bus) is a standard for connecting devices\n" +
                        "• USB 2.0 supports data rates up to 480 Mbps\n" +
                        "• Always connect VCC to +5V and GND to ground\n" +
                        "• D+ and D- are differential data lines\n" +
                        "• Use proper USB cables to avoid data corruption\n" +
                        "• Hot-pluggable - can be connected/disconnected while powered";
                break;
            case "VGA Connector":
                notes = "• VGA (Video Graphics Array) is an analog video standard\n" +
                        "• Supports resolutions up to 2048×1536 at 85Hz\n" +
                        "• RGB signals are analog with 0.7V peak-to-peak\n" +
                        "• Sync signals are TTL level (0V/5V)\n" +
                        "• Use proper 75-ohm coaxial cables for best signal quality\n" +
                        "• Shield all video signals to prevent interference";
                break;
            case "HDMI Connector":
                notes = "• HDMI (High-Definition Multimedia Interface) carries digital audio/video\n" +
                        "• Supports resolutions up to 4K and beyond\n" +
                        "• TMDS (Transition Minimized Differential Signaling) for data transmission\n" +
                        "• Hot-pluggable with automatic device detection\n" +
                        "• Supports HDCP (High-bandwidth Digital Content Protection)\n" +
                        "• Use certified HDMI cables for reliable transmission";
                break;
            case "Ethernet RJ45":
                notes = "• RJ45 connector for Ethernet networking\n" +
                        "• Supports 10/100/1000 Mbps data rates\n" +
                        "• Uses twisted pair cables (Cat5e, Cat6, etc.)\n" +
                        "• TX and RX pairs carry differential signals\n" +
                        "• Maximum cable length: 100 meters\n" +
                        "• Auto-negotiation determines optimal speed and duplex";
                break;
            default:
                notes = "Usage notes and best practices will be displayed here.";
        }

        tvUsageNotes.setText(notes);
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