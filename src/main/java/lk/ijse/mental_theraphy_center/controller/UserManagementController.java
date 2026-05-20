package lk.ijse.mental_theraphy_center.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;

public class UserManagementController {

    @FXML
    private Button PatientReport;

    @FXML
    private TextField UserEmail;

    @FXML
    private TableColumn<?, ?> colEmail;

    @FXML
    private TableColumn<?, ?> colId;

    @FXML
    private TableColumn<?, ?> colName;

    @FXML
    private TableColumn<?, ?> colNumber;

    @FXML
    private Button register;

    @FXML
    private Button resetuser;

    @FXML
    private ComboBox<?> role;

    @FXML
    private TableView<?> tableUser;

    @FXML
    private TextField userSearch;

    @FXML
    private Button userdelete;

    @FXML
    private TextField username;

    @FXML
    private TextField userpassword;

    @FXML
    private Button userupdate;

    @FXML
    void handleCustomerPrint(ActionEvent event) {

    }

    @FXML
    void handleSearchCustomer(KeyEvent event) {

    }

    @FXML
    void handleTableClick(MouseEvent event) {

    }

    @FXML
    void handleUserDelete(ActionEvent event) {

    }

    @FXML
    void handleUserReset(ActionEvent event) {

    }

    @FXML
    void handleUserUpdate(ActionEvent event) {

    }

    @FXML
    void registerUser(ActionEvent event) {

    }

}
