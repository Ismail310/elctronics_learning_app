package com.applov.electronica;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.applov.electronica.Activities.DatasheetDetailsActivity;
import com.applov.electronica.Adapters.DatasheetAdapter;
import com.applov.electronica.Models.DatasheetItem;


import java.util.ArrayList;
import java.util.List;

public class DatasheetsFragment extends Fragment implements DatasheetAdapter.OnDatasheetClickListener {

    private RecyclerView popularComponentsRecyclerView; // Changed variable name for clarity
    private DatasheetAdapter adapter;
    private List<DatasheetItem> datasheetItems;
    // You'll need separate lists and adapters if you use all RecyclerViews from the layout
    // private RecyclerView recentlyViewedRecyclerView;
    // private RecyclerView categoriesRecyclerView;


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_datasheets, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Initialize the RecyclerView you intend to use from your layout
        // Let's use rv_popular_components as an example
        popularComponentsRecyclerView = view.findViewById(R.id.rv_popular_components);
        popularComponentsRecyclerView.setLayoutManager(new GridLayoutManager(getContext(), 2)); // 2 columns

        // Initialize other RecyclerViews if you plan to use them
        // recentlyViewedRecyclerView = view.findViewById(R.id.rv_recently_viewed);
        // categoriesRecyclerView = view.findViewById(R.id.rv_categories);
        // Set their LayoutManagers and Adapters as needed

        datasheetItems = new ArrayList<>();
        setupDatasheetItems(); // Corrected method name

        // Make sure your DatasheetAdapter is designed to take the context or a listener
        // The 'this' refers to OnDatasheetClickListener
        adapter = new DatasheetAdapter(datasheetItems, this);
        popularComponentsRecyclerView.setAdapter(adapter);
    }

    // Renamed method and using corrected DatasheetItem constructor
    private void setupDatasheetItems() {
        // datasheetItems is already initialized in onViewCreated
        // No need for datasheetItems = new ArrayList<>(); here if it's already done.
        // If you want to clear and add, that's fine.

        // Assuming your 'type' string is something like "Microcontroller", "Sensor", etc.
        // Or pass null/empty string if 'type' is not immediately relevant for this constructor
        datasheetItems.add(new DatasheetItem("Arduino Uno", "ATmega328P microcontroller board", "Microcontroller", R.drawable.ic_voltage_divider));
        datasheetItems.add(new DatasheetItem("Raspberry Pi 4", "Single-board computer", "SBC", R.drawable.ic_voltage_divider));
        datasheetItems.add(new DatasheetItem("ESP32", "Wi-Fi & Bluetooth MCU", "Microcontroller", R.drawable.ic_voltage_divider));
        datasheetItems.add(new DatasheetItem("STM32F4", "ARM Cortex-M4 MCU", "Microcontroller", R.drawable.ic_voltage_divider));
        datasheetItems.add(new DatasheetItem("LM358", "Dual operational amplifier", "Op-Amp", R.drawable.ic_voltage_divider));
        datasheetItems.add(new DatasheetItem("NE555", "Timer IC specifications", "Timer IC", R.drawable.ic_voltage_divider));
        datasheetItems.add(new DatasheetItem("74HC595", "8-bit shift register", "Logic IC", R.drawable.ic_voltage_divider));
        datasheetItems.add(new DatasheetItem("L298N", "Motor driver IC", "Driver IC", R.drawable.ic_voltage_divider));
        // Add more items if needed

        // If you want to use the more detailed constructor:
        // datasheetItems.add(new DatasheetItem("Another Component", "Description here", "Type X", R.drawable.your_icon, "Category Y", true));
    }

    @Override
    public void onDatasheetClick(DatasheetItem datasheet) {
        Intent intent = new Intent(getContext(), DatasheetDetailsActivity.class);
        intent.putExtra("datasheet_name", datasheet.getName());
        intent.putExtra("datasheet_description", datasheet.getDescription());
        intent.putExtra("datasheet_icon", datasheet.getIconResId()); // Now this method exists
        // You might also want to pass 'type', 'category', 'isPopular' if needed in DetailsActivity
        // intent.putExtra("datasheet_type", datasheet.getType());
        startActivity(intent);
    }
}




















//import android.content.Intent;
//import android.os.Bundle;
//import android.view.LayoutInflater;
//import android.view.View;
//import android.view.ViewGroup;
//
//import androidx.annotation.NonNull;
//import androidx.annotation.Nullable;
//import androidx.fragment.app.Fragment;
//import androidx.recyclerview.widget.GridLayoutManager;
//import androidx.recyclerview.widget.RecyclerView;
//
//import com.applov.electronica.Activities.DatasheetDetailsActivity;
//import com.applov.electronica.Adapters.DatasheetAdapter;
//import com.applov.electronica.Models.DatasheetItem;
//
//import java.util.ArrayList;
//import java.util.List;
//
//public class DatasheetsFragment extends Fragment implements DatasheetAdapter.OnDatasheetClickListener {
//
//    private RecyclerView recyclerView;
//    private DatasheetAdapter adapter;
//    private List<DatasheetItem> datasheetItems;
//
//    @Override
//    public View onCreateView(LayoutInflater inflater, ViewGroup container,
//                             Bundle savedInstanceState) {
//        return inflater.inflate(R.layout.fragment_datasheets, container, false);
//    }
//
//    @Override
//    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
//        super.onViewCreated(view, savedInstanceState);
//
//        recyclerView = view.findViewById(R.id.rv_datasheets);
//        recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 2));
//
//        datasheetItems = new ArrayList<>();
//        setupDatasheetItems();
//
//        adapter = new DatasheetAdapter(datasheetItems, this);
//        recyclerView.setAdapter(adapter);
//    }
//    private void setupDatasheetList() {
//        datasheetList = new ArrayList<>();
////        datasheetList.add(new DatasheetItem("Arduino Uno", "ATmega328P microcontroller board", R.drawable.ic_arduino));
////        datasheetList.add(new DatasheetItem("Raspberry Pi 4", "Single-board computer specifications", R.drawable.ic_raspberry));
////        datasheetList.add(new DatasheetItem("ESP32", "Wi-Fi & Bluetooth microcontroller", R.drawable.ic_esp32));
////        datasheetList.add(new DatasheetItem("STM32F4", "ARM Cortex-M4 microcontroller", R.drawable.ic_stm32));
////        datasheetList.add(new DatasheetItem("LM358", "Dual operational amplifier", R.drawable.ic_opamp));
////        datasheetList.add(new DatasheetItem("NE555", "Timer IC specifications", R.drawable.ic_timer));
////        datasheetList.add(new DatasheetItem("74HC595", "8-bit shift register", R.drawable.ic_shift_register));
////        datasheetList.add(new DatasheetItem("L298N", "Motor driver IC", R.drawable.ic_motor_driver));
//
//        datasheetList.add(new DatasheetItem("Arduino Uno", "ATmega328P microcontroller board", R.drawable.ic_voltage_divider));
//        datasheetList.add(new DatasheetItem("Raspberry Pi 4", "Single-board computer specifications", R.drawable.ic_voltage_divider));
//        datasheetList.add(new DatasheetItem("ESP32", "Wi-Fi & Bluetooth microcontroller", R.drawable.ic_voltage_divider));
//        datasheetList.add(new DatasheetItem("STM32F4", "ARM Cortex-M4 microcontroller", R.drawable.ic_voltage_divider));
//        datasheetList.add(new DatasheetItem("LM358", "Dual operational amplifier", R.drawable.ic_voltage_divider));
//        datasheetList.add(new DatasheetItem("NE555", "Timer IC specifications", R.drawable.ic_voltage_divider));
//        datasheetList.add(new DatasheetItem("74HC595", "8-bit shift register", R.drawable.ic_voltage_divider));
//        datasheetList.add(new DatasheetItem("L298N", "Motor driver IC", R.drawable.ic_voltage_divider));
//    }
//
//    @Override
//    public void onDatasheetClick(DatasheetItem datasheet) {
//        Intent intent = new Intent(getContext(), DatasheetDetailsActivity.class);
//        intent.putExtra("datasheet_name", datasheet.getName());
//        intent.putExtra("datasheet_description", datasheet.getDescription());
//        intent.putExtra("datasheet_icon", datasheet.getIconResId());
//        startActivity(intent);
//    }
//}