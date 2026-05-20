package lk.ijse.mental_theraphy_center.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;

public class PaymentController {

    @FXML
    private TextField amountField;

    @FXML
    private TableColumn<?, ?> colPayAmount;

    @FXML
    private TableColumn<?, ?> colPayId;

    @FXML
    private TableColumn<?, ?> colPayMethod;

    @FXML
    private TableColumn<?, ?> colPayPatient;

    @FXML
    private TableColumn<?, ?> colPayProgram;

    @FXML
    private TableColumn<?, ?> colPayStatus;

    @FXML
    private Button deletePayment;

    @FXML
    private ComboBox<?> patientCombo;

    @FXML
    private TextField paymentId;

    @FXML
    private ComboBox<?> paymentMethod;

    @FXML
    private Button paymentReport;

    @FXML
    private ComboBox<?> paymentStatus;

    @FXML
    private Label pendingPayments;

    @FXML
    private Button printInvoice;

    @FXML
    private ComboBox<?> programCombo;

    @FXML
    private Button resetPayment;

    @FXML
    private Button savePayment;

    @FXML
    private TextField searchPayment;

    @FXML
    private TableView<?> tablePayment;

    @FXML
    private Label totalCollected;

    @FXML
    private Label totalTransactions;

    @FXML
    private Button updatePayment;

    @FXML
    void handleDeletePayment(ActionEvent event) {

    }

    @FXML
    void handlePatientSelect(ActionEvent event) {

    }

    @FXML
    void handlePaymentPrint(ActionEvent event) {

    }

    @FXML
    void handlePaymentReset(ActionEvent event) {

    }

    @FXML
    void handlePrintInvoice(ActionEvent event) {

    }

    @FXML
    void handleProgramSelect(ActionEvent event) {

    }

    @FXML
    void handleSavePayment(ActionEvent event) {

    }

    @FXML
    void handleSearchPayment(KeyEvent event) {

    }

    @FXML
    void handleTableSelect(MouseEvent event) {

    }

    @FXML
    void handleUpdatePayment(ActionEvent event) {

    }

}
