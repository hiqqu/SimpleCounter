module com.example.javafxcounter {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


    opens com.example.javafxcounter to javafx.fxml;
    exports com.example.javafxcounter;
}