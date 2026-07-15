package com.practiceprojects.grocery.toiletry_inventorymanagementsystem;

import com.practiceprojects.grocery.toiletry_inventorymanagementsystem.manager.ProductManager;
import com.practiceprojects.grocery.toiletry_inventorymanagementsystem.shopping.ShoppingList;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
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
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        //launch();
        
        System.out.println("===================================");
        System.out.println("Grocery & Toiletry Inventory System");
        System.out.println("===================================");
        
        boolean running = true;
        while (running){
            printMenu();
            System.out.println("Enter your choice: ");
            int choice = scanner.nextInt();
            
            switch (choice) {
                case 1 : addGroceryItem();
                case 2 : addToiletryItem();
                case 3 : viewAllGroceries();
                case 4 : viewAllToiletries();
                case 5 : viewLowStockGroceries();
                case 6 : viewLowStockToiletries();
                case 7 : viewExpiredItems();
                case 8 : viewNearExpiredItems();
                case 9 : restockItem();
                case 10 : viewRestockHistory();
                case 11 : generateGroceryList();               
                case 12 : generateToiletryList();
                case 13 : exportGroceryList();
                case 14 : exportToiletryList();
                case 15 : searchByName();
                case 16 : removeProduct();
                case 17 : flagItem();
                case 18 : {
                    System.out.println("Goodbye!");
                    running = false;
                }
                default : System.out.println("Invaild choice. Please enter 1 - 18.");
            }
        }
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
       System.out.println(" 10. View Restock Histroy");
       System.out.println(" 11. Generate Gorcery List");
       System.out.println(" 12. Generate Toiletry List");
       System.out.println(" 13. Export Grocery List");
       System.out.println(" 14. Export Toiletry List");
       System.out.println(" 15. Search By Name");
       System.out.println(" 16. Remove Product");
       System.out.println(" 17. Flag / Unflag Item for restock");
       System.out.println(" 18. Exit");
       System.out.println("--------------------------------------------------------\n");
       
    }

    private static void addGroceryItem() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private static void addToiletryItem() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private static void viewAllGroceries() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private static void viewAllToiletries() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private static void viewLowStockGroceries() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private static void viewLowStockToiletries() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private static void viewExpiredItems() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private static void viewNearExpiredItems() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private static void restockItem() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private static void viewRestockHistory() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private static void generateGroceryList() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private static void generateToiletryList() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private static void exportGroceryList() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private static void exportToiletryList() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private static void searchByName() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private static void removeProduct() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private static void flagItem() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

}