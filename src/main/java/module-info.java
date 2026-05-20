module lk.ijse.mental_theraphy_center {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;

    opens lk.ijse.mental_theraphy_center to javafx.fxml;
    opens lk.ijse.mental_theraphy_center.controller to javafx.fxml;
    opens lk.ijse.mental_theraphy_center.dto to javafx.base;


    exports lk.ijse.mental_theraphy_center;
}