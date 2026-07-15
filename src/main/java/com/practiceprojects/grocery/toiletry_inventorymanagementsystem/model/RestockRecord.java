/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.practiceprojects.grocery.toiletry_inventorymanagementsystem.model;

import java.time.LocalDateTime;

/**
 *
 * @author xmelo
 * A single entry in a product's restock history. created when addRestock is called
 */
public class RestockRecord {
    private LocalDateTime dateRestocked;
    private int quauntityAdded;

    public RestockRecord(int quauntityAdded) {
        this.dateRestocked = LocalDateTime.now();
        this.quauntityAdded = quauntityAdded;       
    }

    public LocalDateTime getDateRestocked() {
        return dateRestocked;
    }

    public int getQuauntityAdded() {
        return quauntityAdded;
    }

    @Override
    public String toString() {
        return "RestockRecord{ " + "Date Restocked: " + dateRestocked + 
                ", Quauntity Added: " + quauntityAdded + " }";
    }
    
    
    
    
}
