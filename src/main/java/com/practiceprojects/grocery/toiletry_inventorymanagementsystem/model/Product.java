/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.practiceprojects.grocery.toiletry_inventorymanagementsystem.model;

import java.util.ArrayList;

/**
 *
 * @author xmelo
 * 
 * Base class for all inventory items.
 * Contains shared fields between groceries and toiletries
 */
public abstract class Product {
    private String id; 
    private String name; 
    private double price;
    private int quantity;
    private String size;
    private int lowStockThreshold;
    private ArrayList<RestockRecord> restockHistory;
    private boolean manuallyFlagged;

    public Product(String id, String name, double price, int quantity, 
            String size, int lowStockThreshold) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.size = size;
        this.lowStockThreshold = lowStockThreshold;
        this.restockHistory = new ArrayList<>();
    }    
        
    public boolean isLowStock(){ 
        return quantity <= lowStockThreshold || manuallyFlagged; 
    }
    
    public void addRestock(int qtyAdded){
        this.quantity += qtyAdded;
        this.manuallyFlagged = false;
        restockHistory.add(new RestockRecord(qtyAdded) );
    }
    
    public void flagLowStock(){
        this.manuallyFlagged = true;
    }
    
    public void unflagLowStock(){
        this.manuallyFlagged = false;
    }
    
    public boolean isManuallyFlagged(){
        return manuallyFlagged;
    }
    
    public String getId() { 
        return id; 
    }    

    public String getName() { 
        return name; 
    }

    public void setName(String name) { 
        this.name = name; 
    }

    public String getSize() { 
        return size; 
    }

    public void setSize(String size) { 
        this.size = size; 
    }

    public double getPrice() { 
        return price; 
    }

    public void setPrice(double price) { 
        this.price = price; 
    }

    public int getQuantity() { 
        return quantity; 
    }

    public void setQuantity(int quantity) { 
        this.quantity = quantity; 
    }

    public int getLowStockThreshold() { 
        return lowStockThreshold; 
    }

    public void setLowStockThreshold(int lowStockThreshold) {
        this.lowStockThreshold = lowStockThreshold;
    }

    public ArrayList<RestockRecord> getRestockHistory() {
        return restockHistory;
    }

    public void setRestockHistory(ArrayList<RestockRecord> restockHistory) {
        this.restockHistory = restockHistory;
    }
    
    @Override
    public String toString(){
        return "[ " + id + " ] " + name + " | " + size + " | Qty: " + quantity
                + " | R" + price;
    }
}
