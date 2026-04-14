module com.example.project_java_2026 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;

    opens com.example.project_java_2026 to javafx.fxml;
    exports com.example.project_java_2026;
}