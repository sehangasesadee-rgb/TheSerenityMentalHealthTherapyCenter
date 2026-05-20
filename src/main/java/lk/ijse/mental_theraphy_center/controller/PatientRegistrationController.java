package lk.ijse.mental_theraphy_center.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;

public class PatientRegistrationController {

    @FXML
    private Label activeRegs;

    @FXML
    private TableColumn<?, ?> colRegDate;

    @FXML
    private TableColumn<?, ?> colRegId;

    @FXML
    private TableColumn<?, ?> colRegPatient;

    @FXML
    private TableColumn<?, ?> colRegProgram;

    @FXML
    private TableColumn<?, ?> colRegStatus;

    @FXML
    private TableColumn<?, ?> colRegTherapist;

    @FXML
    private Button deleteReg;

    @FXML
    private ComboBox<?> patientCombo;

    @FXML
    private Label pendingRegs;

    @FXML
    private ComboBox<?> programCombo;

    @FXML
    private TextField programFee;

    @FXML
    private DatePicker regDate;

    @FXML
    private TextField regId;

    @FXML
    private TextArea regNotes;

    @FXML
    private ComboBox<?> regStatus;

    @FXML
    private Button registrationReport;

    @FXML
    private Button resetReg;

    @FXML
    private Button saveReg;

    @FXML
    private TextField searchReg;

    @FXML
    private TableView<?> tableRegistration;

    @FXML
    private ComboBox<?> therapistCombo;

    @FXML
    private Label totalRegs;

    @FXML
    private Button updateReg;

    @FXML
    void handleDeleteRegistration(ActionEvent event) {

    }

    @FXML
    void handlePatientSelect(ActionEvent event) {

    }

    @FXML
    void handleProgramSelect(ActionEvent event) {

    }

    @FXML
    void handleRegistrationPrint(ActionEvent event) {

    }

    @FXML
    void handleResetRegistration(ActionEvent event) {

    }

    @FXML
    void handleSaveRegistration(ActionEvent event) {

    }

    @FXML
    void handleSearchRegistration(KeyEvent event) {

    }

    @FXML
    void handleTableSelect(MouseEvent event) {

    }

    @FXML
    void handleUpdateRegistration(ActionEvent event) {

    }

}
