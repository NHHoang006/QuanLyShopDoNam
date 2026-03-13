package com.example.ass.model;


import com.example.ass.entity.Product;

public class CartItem {

    private Product product;
    private int quantity = 1;

    public CartItem(Product product) {
        this.product = product;
    }

    public double getAmount() {
        return quantity * product.getPrice();
    }

    // Getter & Setter
    public Product getProduct() { return product; }
    public void setProduct(Product product) { this.product = product; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
}

