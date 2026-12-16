module com.backtoend.midnight_village {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;

    opens com.backtoend.midnight_village to javafx.fxml;
    exports com.backtoend.midnight_village;
}