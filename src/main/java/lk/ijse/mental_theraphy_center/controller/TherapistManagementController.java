package lk.ijse.mental_theraphy_center.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;

public class TherapistManagementController {

    @FXML
    private TextField Specialization;

    @FXML
    private TextField TEmail;

    @FXML
    private TextField TName;

    @FXML
    private TextField TNumber;

    @FXML
    private Button Tdelete;

    @FXML
    private Button Tsave;

    @FXML
    private TextField Tsearch;

    @FXML
    private Button Tupdate;

    @FXML
    private TableColumn<?, ?> colIdT;

    @FXML
    private TableColumn<?, ?> colNameT;

    @FXML
    private TableColumn<?, ?> colPhoneT;

    @FXML
    private TableColumn<?, ?> colSpecialization;

    @FXML
    private TableColumn<?, ?> colemailT;

    @FXML
    private TextField idFieldT;

    @FXML
    private Button resetT;

    @FXML
    private TableView<?> tableTherapist;

    @FXML
    private Button therapistReport;

    @FXML
    void handleSearchCustomer(KeyEvent event) {

    }

    @FXML
    void handleTDelete(ActionEvent event) {

    }

    @FXML
    void handleTReset(ActionEvent event) {

    }

    @FXML
    void handleTUpdate(ActionEvent event) {

    }

    @FXML
    void handleTableClick(MouseEvent event) {

    }

    @FXML
    void handleTherapistPrint(ActionEvent event) {

    }

    @FXML
    void handlesaveT(ActionEvent event) {

    }

}
