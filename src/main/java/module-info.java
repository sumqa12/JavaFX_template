module com.sumqa.javafx_template {
    requires javafx.controls;
    requires javafx.fxml;
    
    requires org.controlsfx.controls;
    
    opens com.sumqa.javafx_template to javafx.fxml;
    exports com.sumqa.javafx_template;
}