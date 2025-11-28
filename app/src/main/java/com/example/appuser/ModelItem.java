package com.example.appuser;

public class ModelItem {
    private String name;
    private String price;
    private String imageUrl; // Add this field

    public ModelItem() {
        // Default constructor required for Firebase
    }

    public ModelItem(String name, String price, String imageUrl) {
        this.name = name;
        this.price = price;
        this.imageUrl = imageUrl;
    }

    public String getName() {
        return name;
    }

    public String getPrice() {
        return price;
    }

    public String getImageUrl() {
        return imageUrl;
    }
}