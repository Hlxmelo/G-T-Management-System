module com.practiceprojects.grocery.toiletry_inventorymanagementsystem {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.practiceprojects.grocery.toiletry_inventorymanagementsystem to javafx.fxml;
    exports com.practiceprojects.grocery.toiletry_inventorymanagementsystem;
}
