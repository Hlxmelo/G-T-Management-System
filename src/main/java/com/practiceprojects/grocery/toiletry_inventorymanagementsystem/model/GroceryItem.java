/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.practiceprojects.grocery.toiletry_inventorymanagementsystem.model;

import com.practiceprojects.grocery.toiletry_inventorymanagementsystem.enums.GroceryCategory;
import java.time.LocalDate;

/**
 *
 * @author xmelo
 * 
 * adds expiry tracking and food category on to of the base class
 */
public class GroceryItem extends Product{
    
    private GroceryCategory category;
    private LocalDate expiryDate;

    // Constructor
    public GroceryItem(String id, String name, double price, int quantity, 
            String size, int lowStockThreshold, LocalDate expiryDate,
            GroceryCategory category) {
        
        super(id, name, price, quantity, size, lowStockThreshold);
        this.category = category;
        this.expiryDate = expiryDate;
    }
    
    
    public boolean isExpired(){ 
        return LocalDate.now().isAfter(expiryDate); 
    }
    
    public boolean isNearExpiry(){        
        return !isExpired() && LocalDate.now().plusDays(3).isAfter(expiryDate);        
    }
    
    public long getDaysUntilExpiry(){        
        return java.time.temporal.ChronoUnit.DAYS.between(
                LocalDate.now(), expiryDate);        
    }
        
//Getters
    public GroceryCategory getCategory() {
        return category;
    }

    public LocalDate getExpiryDate() {
        return expiryDate;
    }
    
//Setters

    public void setCategory(GroceryCategory category) {
        this.category = category;
    }

    public void setExpiryDate(LocalDate expiryDate) {
        this.expiryDate = expiryDate;
    }
    
    @Override
    public String toString(){
        return super.toString() +
                " | Category: " + category +
                " | Expires: " + expiryDate;
    }
    
}
