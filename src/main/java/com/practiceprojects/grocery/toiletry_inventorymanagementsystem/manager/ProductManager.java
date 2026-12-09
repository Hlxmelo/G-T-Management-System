/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.practiceprojects.grocery.toiletry_inventorymanagementsystem.manager;

import com.practiceprojects.grocery.toiletry_inventorymanagementsystem.enums.*;
import com.practiceprojects.grocery.toiletry_inventorymanagementsystem.model.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;

/**
 *
 * @author xmelo
 * All business logic lives here. A single source for the entire inventory
 */
public class ProductManager {
    //All products keyed by ID
    private HashMap<String, Product> inventory;
    //Delegates ID Creation
    private IDGenerator idGenerator;

    public ProductManager() {
        this.inventory = new HashMap<>();
        this.idGenerator = new IDGenerator();
    }
    
    
    //Creates and stroes a GroceryItem
    public void addGroceryItem(String name, double price, int quantity, String size,
            int lowStockThreshold, LocalDate expiryDate, GroceryCategory category){
        
        String id = idGenerator.generateGroceryID(category);
        GroceryItem item = new GroceryItem(id, name, price, quantity, 
            size, lowStockThreshold, expiryDate, category);
        inventory.put(id, item);
        System.out.println("Added: " + item);
        
    }
    
    //Create and store ToiletryItem
    public void addToiletryItem(String name, double price, int quantity, String size,
            int lowStockThreshold, String variant, ToiletryCategory category){
        
        String id = idGenerator.generateToiletryID(category);
        ToiletryItem item; 
        item = new ToiletryItem(id, name, price, quantity, size, 
                lowStockThreshold, variant, category);
        inventory.put(id, item);
        System.out.println("Added: " + item);
    }
    
    //Removes item by ID
    public void removeProduct(String id){
        if (inventory.containsKey(id) ){
            System.out.println("Remove: " + inventory.get(id).getName() );
            inventory.remove(id);
        } else {
                System.out.println("No product found with ID: " + id);
            }
    }
    // restock 
    public void restockProduct(String id, int quantityToAdd){
        if (inventory.containsKey(id) ){
            inventory.get(id).addRestock(quantityToAdd);
            System.out.println("Restock " + inventory.get(id).getName() + 
                    " by " + quantityToAdd + " units." );
        } else{
            System.out.println("No product found with ID: " + id);
        }
    }
    
    public void flagProductLowstock(String id){
        if (inventory.containsKey(id) ){
            inventory.get(id).flagLowStock();
            System.out.println(inventory.get(id).getName() 
                    + " Flagged as low stock");
        } else {
            System.out.println("No product found with ID: " + id);
        }
    }
    
    public void unflagProductLowStock(String id){
        if(inventory.containsKey(id) ){
            inventory.get(id).unflagLowStock();
            System.out.println(inventory.get(id).getName() 
                    + " Unflagged as low stock.");
        } else {
            System.out.println("No product found with ID: " + id);
        }
    }
    
    //Update 
    public void updateProductName(String id, String newName){
        if (inventory.containsKey(id) ){
            inventory.get(id).setName(newName);
            System.out.println("Name update to: " + newName);
        } else {
            System.out.println("No Product found with ID: " + id);
        }
    }
    
    public void updateProductPrice(String id, double newPrice){
        if(inventory.containsKey(id) ){
            inventory.get(id).setPrice(newPrice);
            System.out.println("Price update to: " + newPrice);
        } else {
            System.out.println("No product found with ID: " + id);
        }
    }
    
    public void updateProductSize(String id, String newSize){
        if(inventory.containsKey(id) ){
            inventory.get(id).setSize(newSize);
            System.out.println("Size updated to: " + newSize);
        } else {
            System.out.println("No product found with ID: " + id);
        }
    }
    
    public void updateLowStockThreshold(String id, int newThreshold){
        if(inventory.containsKey(id) ){
            inventory.get(id).setLowStockThreshold(newThreshold);
            System.out.println("Threshold has been updated to: " + newThreshold);
        } else {
            System.out.println("No product found with ID: " + id);
        }
    }
    
    public void updateExpiryDate(String id, LocalDate newExpiryDate){
        Product p = inventory.get(id);
        if (p instanceof GroceryItem){
            ( (GroceryItem) p).setExpiryDate(newExpiryDate);
            System.out.println("Expiry Date update to: " + newExpiryDate);
        } else {
            System.out.println("No product found with ID: " + id);
        }
    }
    
    public void updateVariant(String id, String newVariant){
        Product p = inventory.get(id);
        if (p instanceof ToiletryItem){
            ( (ToiletryItem) p).setVariant(newVariant);
            System.out.println("New variant updated to: " + newVariant);
        } else {
            System.out.println("No product found with ID: " + id);
        }
    }
    
    public void updateGroceryCategory(String id, GroceryCategory newCategory){
        Product p = inventory.get(id);
        if(p instanceof GroceryItem){
            ((GroceryItem) p).setCategory(newCategory);
            System.out.println("Grocery category updated to: " + newCategory);
        } else {
            System.out.println("No product found with ID: " + id);
        }
    }
    
    public void updateToiletryCategory(String id, ToiletryCategory newCategory){
        Product p = inventory.get(id);
        if(p instanceof ToiletryItem){
            ((ToiletryItem) p).setCategory(newCategory);
            System.out.println("Toiletry category updated to: " + newCategory);
        } else {
            System.out.println("No product found with ID: " + id);
        }
    }
    
    //Fetches a single by ProductID  
    public Product getProduuct(String id){ 
        return inventory.get(id); 
    }
    
    //Returns all inventory
    public ArrayList<Product> getAllProducts(){
        
        return new ArrayList<Product>(inventory.values() );
        
    } 
    
    //groceries only
    public ArrayList<GroceryItem> getAllGroceries(){
        ArrayList<GroceryItem> result = new ArrayList<>();
        for(Product p : inventory.values() ){
            if (p instanceof GroceryItem){
                result.add((GroceryItem) p);
            }
        }
        return result;        
    }
    
    //toiletry only
    public ArrayList<ToiletryItem> getAllToiletries(){
        ArrayList<ToiletryItem> result= new ArrayList<>();
        for(Product p : inventory.values() ){
            if (p instanceof ToiletryItem){
                result.add((ToiletryItem) p);
            }
        }
        return result;        
    }
    
    //groceries below threshold
    public ArrayList<GroceryItem> getLowStockGroceries(){
       ArrayList<GroceryItem> result = new ArrayList<>();
       for(GroceryItem item : getAllGroceries() ){
           if(item.isLowStock() ){
               result.add(item);
           }
       }
        return result;       
   }
    
   //toiletries below threshold
    public ArrayList<ToiletryItem> getLowStockToiletries(){
       ArrayList<ToiletryItem> result = new ArrayList<>();
       for(ToiletryItem item : getAllToiletries() ){
           if(item.isLowStock() ){
               result.add(item);
           }
       }
        return result;       
   }
   
   //Groceries past expiry date
    public ArrayList<GroceryItem> getExpiredItems(){
       ArrayList<GroceryItem> result = new ArrayList<>();
       for(GroceryItem item : getAllGroceries() ){
           if(item.isExpired() ){
               result.add(item);
           }
       }       
        return result;
   }
   
    public ArrayList<GroceryItem> getNearExpiredItems(){
       ArrayList<GroceryItem> result = new ArrayList<>();
       for(GroceryItem item : getAllGroceries() ){
           if( item.isNearExpiry() ){
               result.add(item);
           }
       }
       return result;
   }
   
   // Name-base search across all products
    public ArrayList<Product> searchByName(String name){
       ArrayList<Product> result = new ArrayList<>();
       for (Product p : inventory.values() ){
           if(p.getName().toLowerCase().contains(name.toLowerCase() ) ){
               result.add(p);
           }
       }
        return result;       
   }
    
}
