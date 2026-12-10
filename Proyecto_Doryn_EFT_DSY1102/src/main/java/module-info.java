module com.example.proyecto_doryn_eft_dsy1102 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires mysql.connector.j;


    opens com.example.proyecto_doryn_eft_dsy1102 to javafx.fxml;
    opens com.example.proyecto_doryn_eft_dsy1102.controller to javafx.fxml;
    exports com.example.proyecto_doryn_eft_dsy1102;
}
