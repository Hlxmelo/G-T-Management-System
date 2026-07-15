/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.practiceprojects.grocery.toiletry_inventorymanagementsystem.model;

import com.practiceprojects.grocery.toiletry_inventorymanagementsystem.enums.ToiletryCategory;

/**
 *
 * @author xmelo
 * 
 * adds variant and toiletry category
 */
public class ToiletryItem extends Product{
    
    private String variant;
    private ToiletryCategory category;

    public ToiletryItem(String id, String name, double price, int quantity, String size, 
            int lowStockThreshold, String variant, ToiletryCategory category ) {
        
        super(id, name, price, quantity, size, lowStockThreshold);
        this.variant = variant;
        this.category = category;
    }
    
//getters

    public String getVariant() { 
        return variant; 
    }

    public ToiletryCategory getCategory() { 
        return category; 
    }
    
//Setters

    public void setVariant(String variant) { 
        this.variant = variant; 
    }

    public void setCategory(ToiletryCategory category) {
        this.category = category;
    }

    @Override
    public String toString() {
        return super.toString() + " | Category: " + category +
                " | Variant: " + variant;
    }    
    
}
