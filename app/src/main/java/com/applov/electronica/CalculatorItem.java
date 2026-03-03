package com.applov.electronica;

public class CalculatorItem {
    private String title;
    private String description;
    private int iconResourceId;

    public CalculatorItem(String title, String description, int iconResourceId) {
        this.title = title;
        this.description = description;
        this.iconResourceId = iconResourceId;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public int getIconResourceId() {
        return iconResourceId;
    }
}