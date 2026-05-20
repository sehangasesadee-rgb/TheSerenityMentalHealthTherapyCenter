package lk.ijse.mental_theraphy_center.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;

public class TheraphySessionSchedulingController {

    @FXML
    private Button CustomerReport;

    @FXML
    private DatePicker DateField;

    @FXML
    private Button Reschedule;

    @FXML
    private TableColumn<?, ?> colDatesession;

    @FXML
    private TableColumn<?, ?> colIdapp;

    @FXML
    private TableColumn<?, ?> colNamepatient;

    @FXML
    private TableColumn<?, ?> colPrograme;

    @FXML
    private TableColumn<?, ?> colTherapist;

    @FXML
    private TableColumn<?, ?> colendtime;

    @FXML
    private TableColumn<?, ?> colstime;

    @FXML
    private ComboBox<?> etime;

    @FXML
    private TextField idField;

    @FXML
    private TextArea noteField;

    @FXML
    private ComboBox<?> patientField;

    @FXML
    private ComboBox<?> programField;

    @FXML
    private Button rebook;

    @FXML
    private Button recancel;

    @FXML
    private Button rereset;

    @FXML
    private TextField searchSession;

    @FXML
    private ComboBox<?> stime;

    @FXML
    private TableView<?> tablesession;

    @FXML
    private ComboBox<?> therapistField;

    @FXML
    void book(ActionEvent event) {

    }

    @FXML
    void cancelRegistation(ActionEvent event) {

    }

    @FXML
    void handleCustomerPrint(ActionEvent event) {

    }

    @FXML
    void handleReschedule(ActionEvent event) {

    }

    @FXML
    void handleSearchCustomer(KeyEvent event) {

    }

    @FXML
    void handleSearchSession(KeyEvent event) {

    }

    @FXML
    void handleTableClick(MouseEvent event) {

    }

    @FXML
    void handleregistationReset(ActionEvent event) {

    }

}
