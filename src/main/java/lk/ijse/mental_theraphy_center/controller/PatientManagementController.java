package lk.ijse.mental_theraphy_center.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;

public class PatientManagementController {

    @FXML
    private TextField PatientEmail;

    @FXML
    private TextField PatientName;

    @FXML
    private TextField PatientNumber;

    @FXML
    private Button PatientReport;

    @FXML
    private TextField ageField;

    @FXML
    private TableColumn<?, ?> colAge;

    @FXML
    private TableColumn<?, ?> colEmail;

    @FXML
    private TableColumn<?, ?> colId;

    @FXML
    private TableColumn<?, ?> colName;

    @FXML
    private TableColumn<?, ?> colNumber;

    @FXML
    private TextField idField;

    @FXML
    private TextField searchField;

    @FXML
    private TableView<?> tablePatient;

    @FXML
    void handleCustomerPrint(ActionEvent event) {

    }

    @FXML
    void handlePatientDelete(ActionEvent event) {

    }

    @FXML
    void handlePatientReset(ActionEvent event) {

    }

    @FXML
    void handlePatientUpdate(ActionEvent event) {

    }

    @FXML
    void handleSearchCustomer(KeyEvent event) {

    }

    @FXML
    void handleTableClick(MouseEvent event) {

    }

    @FXML
    void savePatient(ActionEvent event) {

    }

}
