module org.example.core_java {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens org.example.core_java to javafx.fxml;
    exports org.example.core_java;
}