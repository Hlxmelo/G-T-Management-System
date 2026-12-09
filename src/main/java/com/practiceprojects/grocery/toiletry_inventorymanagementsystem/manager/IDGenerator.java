/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.practiceprojects.grocery.toiletry_inventorymanagementsystem.manager;

import com.practiceprojects.grocery.toiletry_inventorymanagementsystem.enums.*;
import java.util.HashMap;

/**
 *
 * @author xmelo
 * 
 * generate and tracks structured IDs per category
 */
public class IDGenerator {
    
    //Separate counter per grocery category
    private HashMap<GroceryCategory, Integer> groceryCounters;  
    //Separate counter per toilet category
    private HashMap<ToiletryCategory, Integer> toiletryCounters;

    //Constructor
    public IDGenerator() {
        
        this.groceryCounters = new HashMap<>();
        this.toiletryCounters = new HashMap<>();
        
        // Initialise evry category counter to zero
        for (GroceryCategory category : GroceryCategory.values() ){
            groceryCounters.put(category, 0);
        }
        
        for (ToiletryCategory category : ToiletryCategory.values() ){
            toiletryCounters.put(category, 0);
        }
        
    }
    
    // produces e.g. GRO-DAIRY-001
    public String generateGroceryID(GroceryCategory category){
        int newCount = groceryCounters.get(category) + 1;
        groceryCounters.put(category, newCount);
        return "GRO-" + category.name().toUpperCase() + "-" + String.format("%03d", newCount);
        
    }
    // produces e.g. TOI-HAIR-001
    public String generateToiletryID(ToiletryCategory category){
        int newCount = toiletryCounters.get(category) + 1;
        toiletryCounters.put(category, newCount);
        return "TOI-" + category.name().toUpperCase() + "-" + String.format("%03d", newCount);
    }
    
}
