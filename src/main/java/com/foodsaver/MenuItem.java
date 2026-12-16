package com.foodsaver;

public record MenuItem(String restaurant, String name, String category, double price, int servingSize, double deliveryFee) {
    public double unitPrice() { return price / servingSize; }
}
