package view;

import database.AppointmentDAO;
import database.DoctorDAO;
import database.PatientDAO;
import util.Roles;
import javafx.collections.FXCollections;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import model.*;

public class AppointmentView {

    private User currentUser;

    public AppointmentView(User user) {
        this.currentUser = user;
    }

    public void show(Stage stage) {

        ComboBox<Doctor> doctorBox = new ComboBox<>();
        doctorBox.setItems(FXCollections.observableArrayList(DoctorDAO.getAllDoctors()));

        TextField timeField = new TextField();
        timeField.setPromptText("YYYY-MM-DD HH:MM");
        Button bookBtn = new Button("Book Appointment");
        Button viewBtn = new Button("Load Appointments");
        Button cancelBtn = new Button("Cancel Selected Appointment");

        Label msg = new Label();

        TableView<Appointment> table = new TableView<>();

        TableColumn<Appointment, Integer> idCol = new TableColumn<>("ID");
        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));

        TableColumn<Appointment, String> doctorCol = new TableColumn<>("Doctor");
        doctorCol.setCellValueFactory(new PropertyValueFactory<>("doctorName"));

        TableColumn<Appointment, String> patientCol = new TableColumn<>("Patient");
        patientCol.setCellValueFactory(new PropertyValueFactory<>("patientName"));

        TableColumn<Appointment, String> timeCol = new TableColumn<>("Time");
        timeCol.setCellValueFactory(new PropertyValueFactory<>("appointmentTime"));

        TableColumn<Appointment, String> statusCol = new TableColumn<>("Status");
        statusCol.setCellValueFactory(new PropertyValueFactory<>("status"));

        table.getColumns().addAll(idCol, doctorCol, patientCol, timeCol, statusCol);

        bookBtn.setOnAction(e -> {
        	if (!Roles.PATIENT.equalsIgnoreCase(currentUser.getRole())) {
        	    msg.setText("Only patients can book appointments");
        	    return;
        	}
            
            Patient p = PatientDAO.findByUserId(currentUser.getId());
            Doctor d = doctorBox.getValue();

            if (p == null || d == null) {
                msg.setText("Patient or Doctor not found");
                return;
            }

            boolean booked = AppointmentDAO.bookAppointment(
                    new Appointment(
                            p.getId(),
                            d.getId(),
                            timeField.getText(),
                            "BOOKED"
                    )
            );

            msg.setText(booked ? "Appointment booked" : "Time conflict detected");
        });

        viewBtn.setOnAction(e -> {
            table.setItems(FXCollections.observableArrayList(
                    AppointmentDAO.getAllAppointments()
            ));
        });
        cancelBtn.setOnAction(e -> {
            Appointment selected = table.getSelectionModel().getSelectedItem();
            if (selected != null) {
                AppointmentDAO.cancelAppointment(selected.getId());
                table.setItems(FXCollections.observableArrayList(
                        AppointmentDAO.getAllAppointments()
                ));
                msg.setText("Appointment cancelled");
            }
        });

        VBox root = new VBox(
                10,
                doctorBox,
                timeField,
                bookBtn,
                viewBtn,
                cancelBtn,
                table,
                msg
        );

        Scene scene = new Scene(root, 800, 500);
        stage.setScene(scene);
        stage.setTitle("Appointment System");
        stage.show();
    }
}