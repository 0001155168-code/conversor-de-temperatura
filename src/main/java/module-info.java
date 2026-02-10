module com.example.projetoscenebuilder {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.projetoscenebuilder to javafx.fxml;
    exports com.example.projetoscenebuilder;
}