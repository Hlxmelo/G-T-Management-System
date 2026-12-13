package com.practiceprojects.grocery.toiletry_inventorymanagementsystem;

import com.practiceprojects.grocery.toiletry_inventorymanagementsystem.enums.*;
import com.practiceprojects.grocery.toiletry_inventorymanagementsystem.manager.ProductManager;
import com.practiceprojects.grocery.toiletry_inventorymanagementsystem.model.Product;
import com.practiceprojects.grocery.toiletry_inventorymanagementsystem.model.RestockRecord;
import com.practiceprojects.grocery.toiletry_inventorymanagementsystem.shopping.ShoppingList;
/*import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;*/
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;

/**
 * JavaFX App
 */
public class App /*extends Application*/ {
/*
    private static Scene scene;

    @Override
    public void start(Stage stage) throws IOException {
        scene = new Scene(loadFXML("primary"), 640, 480);
        stage.setScene(scene);
        stage.show();
    }

    static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
    }

    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(fxml + ".fxml"));
        return fxmlLoader.load();
    }
*/    
    
    private static ProductManager pm = new ProductManager();
    private static ShoppingList shoppingList = new ShoppingList();
    private static Scanner scanner = new Scanner(System.in).useLocale(Locale.ROOT);
    
    // Input helpers
    
    private static String readString(String prompt){
        System.out.println(prompt);
        return scanner.nextLine();
    }
    
    private static int readInt(String prompt){
        System.out.println(prompt);
        while (!scanner.hasNextInt() ){
            System.out.println("Please enter valid number.");
            System.out.println(prompt);
            scanner.next();
        }
        int value = scanner.nextInt();
        scanner.nextLine();
        return value;
    }
    
    private static double readDouble(String prompt){
        System.out.println(prompt);
        while(!scanner.hasNextDouble() ){
            System.out.println("Please enter valid number.");
            System.out.println(prompt);
            scanner.next();
        }
        double value = scanner.nextDouble();
        scanner.nextLine();
        return value;
    } 
    
    private static LocalDate isDateValid(String dateInput){
        LocalDate expiryDate = null;
        try {               
                expiryDate = LocalDate.parse(dateInput);
            } catch (DateTimeParseException dtpe) {
                System.out.println("Invalid date. Use YYYY-MM-DD, e.g. 2026-12-31." );
            }
        return expiryDate;
    }
    
    private static int isIntPositive(String prompt){
        int number = readInt(prompt);
        while (number <= 0){
            System.out.println("Please enter a number above 0.");
        }
        return number;
    }
    
    private static double isDoublePositive(String prompt){
        double number = readDouble(prompt);
        while (number < 0){
            System.out.println("Please enter a number above 0.");
        }
        return number;
    }
    
    public static void main(String[] args) {
        //launch();
        
        System.out.println("===================================");
        System.out.println("Grocery & Toiletry Inventory System");
        System.out.println("===================================");
        
        boolean running = true;
        while (running){
            printMenu();
            int choice = readInt("Enter your choice: ");
            
            switch (choice) {
                case 1 : addGroceryItem(); break;
                case 2 : addToiletryItem(); break;
                case 3 : viewAllGroceries(); break;
                case 4 : viewAllToiletries(); break;
                case 5 : viewLowStockGroceries(); break;
                case 6 : viewLowStockToiletries(); break;
                case 7 : viewExpiredItems(); break;
                case 8 : viewNearExpiredItems();break;
                case 9 : restockItem(); break;
                case 10 : flagItemLowStock(); break;
                case 11 : unflagItemLowStock(); break;
                case 12 : viewRestockHistory(); break;
                case 13 : generateGroceryList(); break;       
                case 14 : generateToiletryList(); break;
                case 15 : exportGroceryList(); break;
                case 16 : exportToiletryList(); break;
                case 17 : searchByName(); break;
                case 18 : removeProduct(); break;
                
                case 19 : {
                    System.out.println("Goodbye!");
                    running = false;
                    break;
                }
                default : System.out.println("Invaild choice. Please enter 1 - 19.");
            }
        }
        scanner.close();
    }

    private static void printMenu() {
       System.out.println("\n--------------------------------------------------------");
       System.out.println(" 1.  Add Grocery Item");
       System.out.println(" 2.  Add Toiletry Item");
       System.out.println(" 3.  View All Groceries");
       System.out.println(" 4.  View All Toiletries");
       System.out.println(" 5.  View Low Stock Groceries");
       System.out.println(" 6.  View Low Stock Toiletries");
       System.out.println(" 7.  View Expired Items");
       System.out.println(" 8.  View Near Expired Items");
       System.out.println(" 9.  Restock Item");
       System.out.println(" 10. Flag item for restock");
       System.out.println(" 11. Unflag item for restock");
       System.out.println(" 12. View Restock History");
       System.out.println(" 13. Generate Gorcery List");
       System.out.println(" 14. Generate Toiletry List");
       System.out.println(" 15. Export Grocery List");
       System.out.println(" 16. Export Toiletry List");
       System.out.println(" 17. Search By Name");
       System.out.println(" 18. Remove Product");
       System.out.println(" 19. Exit");
       System.out.println("--------------------------------------------------------\n");
       
    }

    //--Add item
    private static void addGroceryItem() {
        System.out.println("-- Add Grocery Item --");
        String name = readString("Name: ");
        double price = isDoublePositive("Price: R ");        
        int quantity = isIntPositive("Quantity: ");
        String size = readString("Size (e.g. 1kg, 500ml): ");
        int lowStockThreshold = isIntPositive("Low stock threshold: ");
        
        LocalDate expiryDate = null;
        while (expiryDate == null){
            String dateInput = readString("Expiry Date(YYYY-MM-DD): ");
            isDateValid(dateInput);
        }
        
        GroceryCategory category = selectGroceryCategory();
        if(category == null) return;
        
        pm.addGroceryItem(name, price, quantity, size, lowStockThreshold, 
                expiryDate, category);        
        
    }

    private static void addToiletryItem() {
        System.out.println("-- Add Toiletry Item --");
        String name = readString("Name: ");
        double price = isDoublePositive("Price: R ");
        int quantity = isIntPositive("Quantity: ");
        String size = readString("Size (e.g. 1kg, 500ml): ");
        int lowStockThreshold = isIntPositive("Low stock threshold: ");
        String variant = readString("Variant (e.g. Lavender): ");
        
        ToiletryCategory category = selectToiletryCategory();
        if(category == null) return;
        
        pm.addToiletryItem(name, price, quantity, size, lowStockThreshold,
                variant, category);
        
    }    
    //--Category Selector
    private static GroceryCategory selectGroceryCategory() {
        System.out.println("Categories: DAIRY, PRODUCE, MEAT, GRAINS, FROZEN, "
                + "BAKERY, BEVERAGES, SAUCES, SNACKS");
        String input = readString("Enter category: ").toUpperCase();
        try{
            return GroceryCategory.valueOf(input);
        }catch(IllegalArgumentException iae){
            System.out.println("Invalid Category.");
            return null;
        }
    }
    
    private static ToiletryCategory selectToiletryCategory(){
        System.out.println("Categories: HAIR, SKIN, ORAL, CLEANING, "
                + "SEXUAL_WELLNESS");
        String input = readString("Enter Category: ").toUpperCase();
        try{
            return ToiletryCategory.valueOf(input);
        }catch(IllegalArgumentException iae){
            System.out.println("Invalid Category.");
            return null;
        }
    }

    private static void viewAllGroceries() {
        printProductList(new ArrayList<>(pm.getAllGroceries() ) );
    }

    private static void viewAllToiletries() {
        printProductList(new ArrayList<>(pm.getAllToiletries() ) );
    }

    private static void viewLowStockGroceries() {
        printProductList(new ArrayList<>(pm.getLowStockGroceries() ) );
    }

    private static void viewLowStockToiletries() {
        printProductList(new ArrayList<>(pm.getLowStockToiletries() ) );
    }

    private static void viewExpiredItems() {
        printProductList(new ArrayList<>(pm.getExpiredItems() ) );
    }

    private static void viewNearExpiredItems() {
        printProductList(new ArrayList<>(pm.getNearExpiredItems() ) );
    }

    private static void printProductList(ArrayList<? extends Product> list){
        if(list.isEmpty() ){
            System.out.println("No items found.");
            return;
        }
        for (Product p:list){
            System.out.println(p);
        }
    }
    
    //--restock
    private static void restockItem() {
        String id = readString("Enter product ID: ");
        int qty = readInt("Quantity to add: ");
        pm.restockProduct(id, qty);
    }

    private static void viewRestockHistory() {
        String id = readString("Enter product ID: ");
        Product p = pm.getProduct(id);
        if (p == null){
            System.out.println("No product found with ID: " + id);
            return;
        }
        ArrayList<RestockRecord> history = p.getRestockHistory();
        if(history.isEmpty() ){
            System.out.println("No restock history for this item.");
            return;
        }
        for (RestockRecord r : history){
            System.out.println(r);
        }
    }
    
    private static void flagItemLowStock() {
        String id = readString("Enter product ID to flag: ");
        pm.flagProductLowStock(id);
    }
    
    private static void unflagItemLowStock(){ 
        String id = readString("Enter product ID to unflag: ");
        pm.unflagProductLowStock(id);
    }    
    
    //--shopping list
    private static void generateGroceryList() {
        shoppingList.generateGroceryList(pm);
        shoppingList.displayGroceryList();
    }

    private static void generateToiletryList() {
        shoppingList.generateToiletryList(pm);
        shoppingList.displayToiletryList();
    }

    private static void exportGroceryList() {
        /*String userHome = System.getProperty("user.home");
        Path dataDir = Paths.get(userHome,"InventorySystem");
        Path csvFile = dataDir.resolve("inventory.csv");*/
        shoppingList.generateGroceryList(pm);
        String filepath = readString("Enter file name (e.g. Grocery_List.csv): ");
        shoppingList.exportGroceryListToCSV(filepath);
    }

    private static void exportToiletryList() {
        shoppingList.generateToiletryList(pm);
        String filePath = readString("Enter file name (e.g. Toiletry_List.csv): ");
        shoppingList.exportToiletryListToCSV(filePath);
    }

    //--search and remove
    private static void searchByName() {
        String name = readString("Enter name to search: ");
        ArrayList<Product> results = pm.searchByName(name);
        printProductList(results);
    }

    private static void removeProduct() {
        String id = readString("Enter product ID of Item to be Removed: ");
        pm.removeProduct(id);
    }
  
}