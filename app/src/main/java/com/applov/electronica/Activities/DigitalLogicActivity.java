package com.applov.electronica.Activities;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import com.applov.electronica.R;

public class DigitalLogicActivity extends AppCompatActivity {


    private ImageView backButton;
    private TextView tabBoolean, tabGates, tabTruthTables, tabKMaps;
    private EditText editBooleanExpression;
    private TextView operatorAnd, operatorOr, operatorXor, operatorNand, operatorNor;
    private LinearLayout operatorNot;
    private TextView textSimplified;
    private Button buttonClear, buttonCalculate;
    private String currentTab = "Boolean";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_digital_logic);

        initViews();
        setupClickListeners();
        setupTabs();
        setupOperatorButtons();
        setupSampleData();
    }

    private void initViews() {
        backButton = findViewById(R.id.btn_back);
        
        tabBoolean = findViewById(R.id.tab_boolean);
        tabGates = findViewById(R.id.tab_gates);
        tabTruthTables = findViewById(R.id.tab_truth_tables);
        tabKMaps = findViewById(R.id.tab_kmaps);
        
        editBooleanExpression = findViewById(R.id.edit_boolean_expression);
        
        operatorAnd = findViewById(R.id.btn_and);
        operatorOr = findViewById(R.id.btn_or);
        operatorNot = findViewById(R.id.btn_not);
        operatorXor = findViewById(R.id.btn_xor);
        operatorNand = findViewById(R.id.btn_nand);
        operatorNor = findViewById(R.id.btn_nor);
        
        textSimplified = findViewById(R.id.text_simplified);
        
        buttonClear = findViewById(R.id.btn_clear);
        buttonCalculate = findViewById(R.id.btn_calculate);
    }

    private void setupClickListeners() {
        backButton.setOnClickListener(v -> finish());
        
        buttonCalculate.setOnClickListener(v -> calculateExpression());
        buttonClear.setOnClickListener(v -> clearAll());
    }

    private void setupTabs() {
        View.OnClickListener tabClickListener = v -> {
            TextView clickedTab = (TextView) v;
            selectTab(clickedTab.getText().toString());
        };
        
        tabBoolean.setOnClickListener(tabClickListener);
        tabGates.setOnClickListener(tabClickListener);
        tabTruthTables.setOnClickListener(tabClickListener);
        tabKMaps.setOnClickListener(tabClickListener);
        
        // Set initial tab
        selectTab("Boolean");
    }

    private void selectTab(String tabName) {
        currentTab = tabName;
        
        // Reset all tabs
        resetTabAppearance(tabBoolean);
        resetTabAppearance(tabGates);
        resetTabAppearance(tabTruthTables);
        resetTabAppearance(tabKMaps);
        
        // Highlight selected tab
        TextView selectedTab = null;
        switch (tabName) {
            case "Boolean":
                selectedTab = tabBoolean;
                break;
            case "Gates":
                selectedTab = tabGates;
                break;
            case "Truth Tables":
                selectedTab = tabTruthTables;
                break;
            case "K-Maps":
                selectedTab = tabKMaps;
                break;
        }
        
        if (selectedTab != null) {
            selectedTab.setBackground(ContextCompat.getDrawable(this, R.drawable.tab_selected_background));
            selectedTab.setTextColor(ContextCompat.getColor(this, android.R.color.white));
        }
        
        updateContentForTab(tabName);
    }

    private void resetTabAppearance(TextView tab) {
        tab.setBackground(null);
        tab.setTextColor(ContextCompat.getColor(this, R.color.text_secondary));
    }

    private void updateContentForTab(String tabName) {
        switch (tabName) {
            case "Boolean":
                // Show boolean algebra content
                break;
            case "Gates":
                // Show logic gates content
                break;
            case "Truth Tables":
                // Show truth tables content
                break;
            case "K-Maps":
                // Show Karnaugh maps content
                break;
        }
    }

    private void setupOperatorButtons() {
        operatorAnd.setOnClickListener(v -> insertOperator(" AND "));
        operatorOr.setOnClickListener(v -> insertOperator(" OR "));
        operatorNot.setOnClickListener(v -> insertOperator("NOT "));
        operatorXor.setOnClickListener(v -> insertOperator(" XOR "));
        operatorNand.setOnClickListener(v -> insertOperator(" NAND "));
        operatorNor.setOnClickListener(v -> insertOperator(" NOR "));
    }

    private void insertOperator(String operator) {
        int start = editBooleanExpression.getSelectionStart();
        int end = editBooleanExpression.getSelectionEnd();
        String currentText = editBooleanExpression.getText().toString();
        
        String newText = currentText.substring(0, start) + operator + currentText.substring(end);
        editBooleanExpression.setText(newText);
        editBooleanExpression.setSelection(start + operator.length());
    }

    private void setupSampleData() {
        // Setup sample simplified expression
        textSimplified.setText("A AND (B OR !C)");
    }

    private void calculateExpression() {
        String expression = editBooleanExpression.getText().toString().trim();
        
        if (TextUtils.isEmpty(expression)) {
            Toast.makeText(this, "Please enter a Boolean expression", Toast.LENGTH_SHORT).show();
            return;
        }
        
        try {
            // Simplified expression calculation
            String simplified = simplifyExpression(expression);
            textSimplified.setText(simplified);
            
            Toast.makeText(this, "Expression calculated successfully", Toast.LENGTH_SHORT).show();
            
        } catch (Exception e) {
            Toast.makeText(this, "Error calculating expression: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    private String simplifyExpression(String expression) {
        // Basic simplification logic
        String simplified = expression;
        
        // Replace common patterns
        simplified = simplified.replace(" AND ", " ∧ ");
        simplified = simplified.replace(" OR ", " ∨ ");
        simplified = simplified.replace("NOT ", "¬");
        simplified = simplified.replace(" XOR ", " ⊕ ");
        simplified = simplified.replace(" NAND ", " ↑ ");
        simplified = simplified.replace(" NOR ", " ↓ ");
        
        // Apply basic simplification rules
        simplified = simplified.replace("A ∧ A", "A");
        simplified = simplified.replace("A ∨ A", "A");
        simplified = simplified.replace("A ∧ ¬A", "0");
        simplified = simplified.replace("A ∨ ¬A", "1");
        
        return simplified;
    }

    private String generateTruthTable(String expression) {
        StringBuilder table = new StringBuilder();
        
        // Extract variables (simplified approach)
        java.util.Set<Character> variables = new java.util.HashSet<>();
        for (char c : expression.toCharArray()) {
            if (Character.isLetter(c) && Character.isUpperCase(c)) {
                variables.add(c);
            }
        }
        
        // Create header
        for (Character var : variables) {
            table.append(var).append("    ");
        }
        table.append("Result\n");
        
        // Generate rows (simplified for demonstration)
        int numVars = variables.size();
        int numRows = (int) Math.pow(2, numVars);
        
        for (int i = 0; i < numRows; i++) {
            for (int j = 0; j < numVars; j++) {
                int bit = (i >> (numVars - 1 - j)) & 1;
                table.append(bit).append("    ");
            }
            // Simplified result calculation
            int result = i % 2; // Placeholder logic
            table.append(result).append("\n");
        }
        
        return table.toString();
    }

    private void clearAll() {
        editBooleanExpression.setText("");
        textSimplified.setText("Simplified expression will appear here");
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}

