package com.applov.electronica.Fragments;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.applov.electronica.Activities.DatasheetDetailsActivity;
import com.applov.electronica.Adapters.DatasheetAdapter;
import com.applov.electronica.Models.DatasheetItem;
import com.applov.electronica.R;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DatasheetsFragment extends Fragment implements DatasheetAdapter.OnDatasheetClickListener {

    private RecyclerView recentlyViewedRecyclerView;
    private RecyclerView categoriesRecyclerView; // Added for completeness, needs adapter
    private RecyclerView popularComponentsRecyclerView;

    private DatasheetAdapter recentAdapter;
    private DatasheetAdapter popularAdapter;
    // private DatasheetAdapter categoriesAdapter; // You'll need an adapter for categories

    private EditText searchEditText;

    private List<DatasheetItem> allComponents;
    private List<DatasheetItem> recentlyViewedList; // Renamed for clarity
    private List<DatasheetItem> popularComponentsList; // Renamed for clarity
    private Map<String, List<DatasheetItem>> categoryMap;
    // For categories RecyclerView, you might want a List<String> of category names
    // or a List<CategoryDisplayItem> if categories have icons etc.
    private List<String> categoryNames;


    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_datasheets, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        initializeViews(view);
        setupData(); // Call this before setupAdapters
        setupAdapters();
        setupSearch();
    }

    private void initializeViews(View view) {
        searchEditText = view.findViewById(R.id.et_search);
        recentlyViewedRecyclerView = view.findViewById(R.id.rv_recently_viewed);
        categoriesRecyclerView = view.findViewById(R.id.rv_categories);
        popularComponentsRecyclerView = view.findViewById(R.id.rv_popular_components);

        recentlyViewedRecyclerView.setLayoutManager(
                new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
        // For categories, you might want a GridLayoutManager or LinearLayoutManager
        categoriesRecyclerView.setLayoutManager(
                new LinearLayoutManager(getContext())); // Or GridLayoutManager
        popularComponentsRecyclerView.setLayoutManager(
                new LinearLayoutManager(getContext())); // Default vertical
    }

    private void setupData() {
        allComponents = new ArrayList<>();
        recentlyViewedList = new ArrayList<>();
        popularComponentsList = new ArrayList<>();
        categoryMap = new HashMap<>();
        categoryNames = new ArrayList<>();


        // Initialize categories and add to categoryNames list
        addCategory("Microcontrollers");
        addCategory("Voltage Regulators");
        addCategory("Timers");
        addCategory("Sensors");
        addCategory("Logic ICs");
        addCategory("Op-Amps");

        // Add components with their respective icons
        // Using R.drawable.ic_datashhet as a placeholder - replace with actual icons
        addComponent("ATmega328P", "8-bit AVR RISC-based microcontroller",
                "microcontroller", "Microcontrollers", true, R.drawable.ic_component); // Example icon
        addComponent("ESP32", "Powerful Wi-Fi & Bluetooth MCU",
                "microcontroller", "Microcontrollers", true, R.drawable.ic_component); // Example icon
        addComponent("LM7805", "5V Linear Voltage Regulator",
                "regulator", "Voltage Regulators", true, R.drawable.ic_power_calc);
        addComponent("LM317", "Adjustable Linear Voltage Regulator",
                "regulator", "Voltage Regulators", false, R.drawable.ic_power_calc);
        addComponent("NE555", "Precision Timing Circuit",
                "timer", "Timers", true, R.drawable.ic_frequency);
        addComponent("CD4060", "14-Stage Binary Counter/Divider",
                "timer", "Timers", false, R.drawable.ic_frequency);
        addComponent("DHT11", "Temperature and Humidity Sensor",
                "sensor", "Sensors", true, R.drawable.ic_filter);
        addComponent("MPU6050", "6-Axis Motion Tracking Device",
                "sensor", "Sensors", false, R.drawable.ic_filter);
        addComponent("74HC595", "8-bit Shift Register",
                "logic", "Logic ICs", true, R.drawable.ic_datashhet); // Placeholder icon


        // Simulate adding some components to recently viewed

        // Simulate adding some components to recently viewed
        if (!allComponents.isEmpty() && categoryMap.containsKey("Microcontrollers")) {
            List<DatasheetItem> microcontrollers = categoryMap.get("Microcontrollers");
            if (microcontrollers != null && !microcontrollers.isEmpty()) {
                recentlyViewedList.add(microcontrollers.get(0)); // ATmega328P
            }
        }
        if (categoryMap.containsKey("Voltage Regulators")) {
            List<DatasheetItem> regulators = categoryMap.get("Voltage Regulators");
            if (regulators != null && !regulators.isEmpty()) {
                recentlyViewedList.add(regulators.get(0)); // LM7805
            }
        }
        if (categoryMap.containsKey("Timers")) {
            List<DatasheetItem> timers = categoryMap.get("Timers");
            if (timers != null && !timers.isEmpty()) {
                recentlyViewedList.add(timers.get(0)); // NE555
            }
        }
    }

    private void addCategory(String categoryName) {
        if (!categoryMap.containsKey(categoryName)) {
            categoryMap.put(categoryName, new ArrayList<>());
            categoryNames.add(categoryName);
        }
    }


    private void addComponent(String name, String description, String type, String category,
                              boolean isPopular, int iconResId) {
        // Using the constructor that includes iconResId
        DatasheetItem item = new DatasheetItem(name, description, type, iconResId, category, isPopular);
        allComponents.add(item);

        List<DatasheetItem> categorySpecificList = categoryMap.get(category);
        if (categorySpecificList != null) {
            categorySpecificList.add(item);
        } else {
            // Handle case where category might not have been pre-initialized (optional)
            // Log.w("DatasheetsFragment", "Category not found for: " + category);
        }

        if (isPopular) {
            popularComponentsList.add(item);
        }
    }

    private void setupAdapters() {
        // For recentlyViewedRecyclerView, use the horizontal layout
        recentAdapter = new DatasheetAdapter(recentlyViewedList, this, true); // true for isHorizontalLayout
        recentlyViewedRecyclerView.setAdapter(recentAdapter);

        popularAdapter = new DatasheetAdapter(popularComponentsList, this, false); // false for vertical (default)
        popularComponentsRecyclerView.setAdapter(popularAdapter);

        // --- Setup Categories RecyclerView ---
        // You'll need a different adapter for categories, as it likely displays category names or cards,
        // not individual DatasheetItems directly in the same way.
        // Example: CategoryAdapter (you would need to create this adapter)
        /*
        CategoryAdapter categoriesAdapter = new CategoryAdapter(categoryNames, categoryName -> {
            // Handle category click: filter allComponents or navigate
            List<DatasheetItem> itemsInCategory = categoryMap.get(categoryName);
            if (itemsInCategory != null) {
                popularAdapter.updateItems(itemsInCategory); // Show items of this category in the popular list
            }
        });
        categoriesRecyclerView.setAdapter(categoriesAdapter);
        */
        // For now, if you don't have a CategoryAdapter, comment out setting its adapter
        // or provide a placeholder.
    }

    private void setupSearch() {
        searchEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterComponents(s.toString().toLowerCase().trim());
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });
    }

    private void filterComponents(String query) {
        if (query.isEmpty()) {
            popularAdapter.updateItems(popularComponentsList); // Show all popular if query is empty
            return;
        }
        List<DatasheetItem> filteredList = new ArrayList<>();
        for (DatasheetItem item : allComponents) { // Search in all components
            if (item.getName().toLowerCase().contains(query) ||
                    item.getDescription().toLowerCase().contains(query) ||
                    item.getType().toLowerCase().contains(query) ||
                    (item.getCategory() != null && item.getCategory().toLowerCase().contains(query))) {
                filteredList.add(item);
            }
        }
        popularAdapter.updateItems(filteredList); // Update the adapter for popular components,
        // or you might want a dedicated search results RecyclerView
    }

    @Override
    public void onDatasheetClick(DatasheetItem datasheet) {
        // Add to recently viewed if not already present (simple check by object reference or .equals())
        if (!recentlyViewedList.contains(datasheet)) {
            recentlyViewedList.add(0, datasheet); // Add to the beginning
            // Limit the size of recently viewed list
            int maxRecentItems = 5; // Define your limit
            if (recentlyViewedList.size() > maxRecentItems) {
                recentlyViewedList.remove(recentlyViewedList.size() - 1); // Remove from the end
            }
            if (recentAdapter != null) { // Null check for adapter
                recentAdapter.notifyDataSetChanged(); // Or more specific notifyItemInserted/Removed
            }
        }

        Intent intent = new Intent(getActivity(), DatasheetDetailsActivity.class);
        // Use consistent keys or define constants for these
        intent.putExtra("datasheet_name", datasheet.getName());
        intent.putExtra("datasheet_description", datasheet.getDescription());
        intent.putExtra("datasheet_icon", datasheet.getIconResId()); // Pass the icon ID
        intent.putExtra("datasheet_type", datasheet.getType());
        intent.putExtra("datasheet_category", datasheet.getCategory());
        intent.putExtra("datasheet_is_popular", datasheet.isPopular());
        startActivity(intent);
    }
}




















//public class DatasheetsFragment extends Fragment implements DatasheetAdapter.OnDatasheetClickListener {
//
//    private RecyclerView recentlyViewedRecyclerView;
//    private RecyclerView categoriesRecyclerView;
//    private RecyclerView popularComponentsRecyclerView;
//    private DatasheetAdapter recentAdapter;
//    private DatasheetAdapter popularAdapter;
//    private EditText searchEditText;
//    private List<DatasheetItem> allComponents;
//    private List<DatasheetItem> recentlyViewed;
//    private List<DatasheetItem> popularComponents;
//    private Map<String, List<DatasheetItem>> categoryMap;
//
//    @Nullable
//    @Override
//    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
//        return inflater.inflate(R.layout.fragment_datasheets, container, false);
//    }
//
//    @Override
//    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
//        super.onViewCreated(view, savedInstanceState);
//
//        initializeViews(view);
//        setupData();
//        setupAdapters();
//        setupSearch();
//    }
//
//    private void initializeViews(View view) {
//        searchEditText = view.findViewById(R.id.et_search);
//        recentlyViewedRecyclerView = view.findViewById(R.id.rv_recently_viewed);
//        categoriesRecyclerView = view.findViewById(R.id.rv_categories);
//        popularComponentsRecyclerView = view.findViewById(R.id.rv_popular_components);
//
//        // Set up RecyclerViews with appropriate LayoutManagers
//        recentlyViewedRecyclerView.setLayoutManager(
//            new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL,
//                    false));
//        categoriesRecyclerView.setLayoutManager(
//            new LinearLayoutManager(getContext()));
//        popularComponentsRecyclerView.setLayoutManager(
//            new LinearLayoutManager(getContext()));
//    }
//
//    private void setupData() {
//        allComponents = new ArrayList<>();
//        recentlyViewed = new ArrayList<>();
//        popularComponents = new ArrayList<>();
//        categoryMap = new HashMap<>();
//
//        // Initialize categories
//        categoryMap.put("Microcontrollers", new ArrayList<>());
//        categoryMap.put("Voltage Regulators", new ArrayList<>());
//        categoryMap.put("Timers", new ArrayList<>());
//        categoryMap.put("Sensors", new ArrayList<>());
//
//        // Add components
//        addComponent("ATmega328P", "8-bit AVR RISC-based microcontroller " +
//                        "with 32KB flash memory",
//                "microcontroller", "Microcontrollers", true);
//        addComponent("ESP32", "Powerful Wi-Fi & Bluetooth MCU for IoT " +
//                        "applications",
//                "microcontroller", "Microcontrollers", true);
//        addComponent("LM7805", "5V Linear Voltage Regulator",
//                "regulator", "Voltage Regulators", true);
//        addComponent("LM317", "Adjustable Linear Voltage Regulator",
//                "regulator", "Voltage Regulators", false);
//        addComponent("NE555", "Precision Timing Circuit",
//                "timer", "Timers", true);
//        addComponent("CD4060", "14-Stage Ripple Carry Binary Counter/Divider " +
//                        "and Oscillator",
//                "timer", "Timers", false);
//        addComponent("DHT11", "Temperature and Humidity Sensor",
//                "sensor", "Sensors", true);
//        addComponent("MPU6050", "6-Axis Motion Tracking Device",
//                "sensor", "Sensors", false);
//
//        // Add some components to recently viewed (this would normally be managed by user interaction)
//        recentlyViewed.add(categoryMap.get("Microcontrollers").get(0)); // ATmega328P
//        recentlyViewed.add(categoryMap.get("Voltage Regulators").get(0)); // LM7805
//        recentlyViewed.add(categoryMap.get("Timers").get(0)); // NE555
//    }
//
//    private void addComponent(String name, String description, String type, String category,
//                              boolean isPopular) {
//        DatasheetItem item = new DatasheetItem(name, description, type);
//        allComponents.add(item);
//        categoryMap.get(category).add(item);
//        if (isPopular) {
//            popularComponents.add(item);
//        }
//    }
//
//    private void setupAdapters() {
//        recentAdapter = new DatasheetAdapter(recentlyViewed, this);
//        recentlyViewedRecyclerView.setAdapter(recentAdapter);
//
//        popularAdapter = new DatasheetAdapter(popularComponents, this);
//        popularComponentsRecyclerView.setAdapter(popularAdapter);
//    }
//
//    private void setupSearch() {
//        searchEditText.addTextChangedListener(new TextWatcher() {
//            @Override
//            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
//
//            @Override
//            public void onTextChanged(CharSequence s, int start, int before, int count) {
//                filterComponents(s.toString().toLowerCase().trim());
//            }
//
//            @Override
//            public void afterTextChanged(Editable s) {}
//        });
//    }
//
//    private void filterComponents(String query) {
//        List<DatasheetItem> filteredList = new ArrayList<>();
//        for (DatasheetItem item : allComponents) {
//            if (item.getName().toLowerCase().contains(query) ||
//                item.getDescription().toLowerCase().contains(query)) {
//                filteredList.add(item);
//            }
//        }
//        popularAdapter.updateItems(filteredList);
//    }
//
//    @Override
//    public void onDatasheetClick(DatasheetItem datasheet) {
//        // Add to recently viewed if not already present
//        if (!recentlyViewed.contains(datasheet)) {
//            recentlyViewed.add(0, datasheet);
//            if (recentlyViewed.size() > 3) {
//                recentlyViewed.remove(recentlyViewed.size() - 1);
//            }
//            recentAdapter.notifyDataSetChanged();
//        }
//
//        // Launch details activity
//        Intent intent = new Intent(getActivity(), DatasheetDetailsActivity.class);
//        intent.putExtra("component_name", datasheet.getName());
//        intent.putExtra("component_description", datasheet.getDescription());
//        intent.putExtra("component_type", datasheet.getType());
//        startActivity(intent);
//    }
//}
