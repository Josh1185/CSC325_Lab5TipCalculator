module com.example.module5_tipcalculator {
    requires javafx.controls;
    requires javafx.fxml;


    opens joshiehle.module5_tipcalculator to javafx.fxml;
    exports joshiehle.module5_tipcalculator;
}