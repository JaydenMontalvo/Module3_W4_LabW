module laptop.jay.module3_w4_lab {
    requires javafx.controls;
    requires javafx.fxml;


    opens laptop.jay.module3_w4_lab to javafx.fxml;
    exports laptop.jay.module3_w4_lab;
}