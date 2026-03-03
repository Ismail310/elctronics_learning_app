package com.applov.electronica.Models;

import java.util.Objects;

public class DatasheetItem {

    private String name;
    private String description;
    private String type; // You might want to keep this for categorization
    private int iconResId; // Added for the drawable resource ID
    private String category;
    private boolean isPopular;

    // Constructor to include icon
    public DatasheetItem(String name, String description, String type, int iconResId) {
        this.name = name;
        this.description = description;
        this.type = type; // Keep or remove based on whether you still need 'type' string
        this.iconResId = iconResId;
    }

    public DatasheetItem(String name, String description, String type, int iconResId, String category, boolean isPopular) {
        this.name = name;
        this.description = description;
        this.type = type;
        this.iconResId = iconResId;
        this.category = category;
        this.isPopular = isPopular;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getIconResId() { // Getter for the icon
        return iconResId;
    }

    public void setIconResId(int iconResId) {
        this.iconResId = iconResId;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public boolean isPopular() {
        return isPopular;
    }

    public void setPopular(boolean popular) {
        isPopular = popular;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        DatasheetItem that = (DatasheetItem) o;
        return iconResId == that.iconResId && // Consider icon in equals if it defines uniqueness
                Objects.equals(name, that.name) &&
                Objects.equals(type, that.type);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, type, iconResId);
    }
}
