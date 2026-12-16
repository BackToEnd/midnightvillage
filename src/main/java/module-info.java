module com.backtoend.midnight_village {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.apache.logging.log4j;

    opens com.backtoend.midnight_village to javafx.fxml;
    exports com.backtoend.midnight_village;
}