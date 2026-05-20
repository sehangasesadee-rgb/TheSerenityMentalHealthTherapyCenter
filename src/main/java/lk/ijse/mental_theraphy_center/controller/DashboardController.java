package lk.ijse.mental_theraphy_center.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import lk.ijse.mental_theraphy_center.App;

import java.io.IOException;

public class DashboardController {

    @FXML
    private Label activeUsers;

    @FXML
    private TableColumn<?, ?> colSessionDate;

    @FXML
    private TableColumn<?, ?> colSessionId;

    @FXML
    private TableColumn<?, ?> colSessionPatient;

    @FXML
    private TableColumn<?, ?> colSessionStatus;

    @FXML
    private TableColumn<?, ?> colSessionTherapist;

    @FXML
    private Label dateLabel;

    @FXML
    private TableView<?> recentSessionsTable;

    @FXML
    private Label sessionsToday;

    @FXML
    private Label totalPatients;

    @FXML
    private Label totalPrograms;

    @FXML
    private Label totalTherapists;

    @FXML
    void handlePatients(ActionEvent event) throws IOException {
        App.setRoot("Patient_Management");

    }

    @FXML
    void handlePrograms(ActionEvent event) throws IOException {
        App.setRoot("Therapy_Program_Management");

    }

    @FXML
    void handleSessions(ActionEvent event) throws IOException {
        App.setRoot("Therapy_Session_Scheduling");

    }

    @FXML
    void handleTherapists(ActionEvent event) throws IOException {
        App.setRoot("Therapist_Management");

    }

    @FXML
    void logout(ActionEvent event) throws IOException {
        App.setRoot("login");

    }

    @FXML
    void navigateToDashboard(ActionEvent event) throws IOException {
        App.setRoot("Dashboard");

    }

    @FXML
    void navigateToPatient(ActionEvent event) throws IOException {
        App.setRoot("Patient_Management");
    }

    @FXML
    void navigateToPrograms(ActionEvent event) throws IOException {
        App.setRoot("Therapy_Program_Management");

    }

    @FXML
    void navigateToSessions(ActionEvent event) throws IOException {
        App.setRoot("Therapy_Session_Scheduling");

    }

    @FXML
    void navigateToTherapists(ActionEvent event) throws IOException {
        App.setRoot("Therapist_Management");

    }

    @FXML
    void navigateToUser(ActionEvent event) throws IOException {
        App.setRoot("User_Management");

    }

}
