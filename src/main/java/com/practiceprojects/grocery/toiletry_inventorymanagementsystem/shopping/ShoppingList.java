/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.practiceprojects.grocery.toiletry_inventorymanagementsystem.shopping;

import com.practiceprojects.grocery.toiletry_inventorymanagementsystem.manager.ProductManager;
import com.practiceprojects.grocery.toiletry_inventorymanagementsystem.model.GroceryItem;
import com.practiceprojects.grocery.toiletry_inventorymanagementsystem.model.ToiletryItem;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

/**
 *
 * @author xmelo
 * 
 * Generates, displays and exports separate shopping lists for groceries and toiletries
 */
public class ShoppingList {
    private ArrayList<GroceryItem> groceryList;
    private ArrayList<ToiletryItem> toiletryList;

    public ShoppingList() {
        this.groceryList = new ArrayList<>();
        this.toiletryList = new ArrayList<>();
    }
    
    
    
    //Grocery List
    public void generateGroceryList(ProductManager pm){
        groceryList = pm.getLowStockGroceries();
        System.out.println("Grocery shopping list generated. " 
                + groceryList.size() + " item(s) need restocking.");
    }
    public void displayGroceryList(){
        System.out.println("\n==== Grocery Shopping List ====");
          if (groceryList.isEmpty() ){
              System.out.println("No groceries need to be restocked");
              return;
          }
          for (GroceryItem item : groceryList){
              System.out.println("[ " + item.getId() + " ]" 
                      + item.getName() + " | " + item.getSize() 
                      + " | Qty: " + item.getQuantity() 
                      + " | R " + item.getPrice() 
                      + (item.isManuallyFlagged() ? " | Manually flagged: " : "")
                    );
          }
          System.out.println("===============\n");  
    }
    
    public void exportGroceryListToCSV(String filepath){
        try{
            try (FileWriter writer = new FileWriter(filepath) ) {
                writer.write("ID, Name, Size, Quantity, Price, Category, Expiry Date\n");
                for (GroceryItem item : groceryList){
                    writer.write(
                            item.getId() + ","
                                    + item.getName() + ","
                                    + item.getSize() + ","
                                    + item.getQuantity() + ","
                                    + item.getPrice() + ","
                                    + item.getCategory() + ","
                                    + item.getExpiryDate() + "\n"
                    );
                }
            }
            System.out.println("Grocery list exported to: " + filepath);
        }catch (IOException ioe){
            System.out.println("Export failed: " + ioe.getMessage() );
        }
    }
    
    //Toiletry List
    public void generateToiletryList(ProductManager pm){
        toiletryList = pm.getLowStockToiletries();
        System.out.println("Toiletry shopping list generated. " 
                + toiletryList.size() + " item(s) need to be restocked");
    }
    
    public void displayToiletryList(){
        System.out.println("\n==== Toiletry Shopping List ====");
        if (toiletryList.isEmpty() ){
            System.out.println("No toiletries need to be restocked");
            return;
        }
        for (ToiletryItem item : toiletryList){
            System.out.println("[ " + item.getId() + " ]" 
                    + item.getName() + " | " + item.getSize() 
                    + " | Qty: " + item.getQuantity() 
                    + " | R " + item.getPrice() 
                    + (item.isManuallyFlagged() ? " | Manually flagged" : "")
            );
        }
        System.out.println("===================\n");
    }
    
    public void exportToiletryListToCSV(String filepath){
        try{
            try (FileWriter writer = new FileWriter(filepath) ) {
                writer.write("ID,Name,Size,Quantity,Price,Category,Variant\n");
                for (ToiletryItem item : toiletryList){
                    writer.write(
                                item.getId() + ", "
                                        + item.getName() + ","
                                        + item.getSize() + ","
                                        + item.getQuantity() + ","
                                        + item.getPrice() + ","
                                        + item.getCategory() + ","
                                        + item.getVariant() + "\n"
                    );
                }
            }
            System.out.println("Toiletry list exported to: " + filepath);
        }catch (IOException ioe){
            System.out.println("File export failed: " + ioe.getMessage() );
        }
        
    }
    
}
