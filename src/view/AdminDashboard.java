package view;

import database.PatientDAO;
import database.DoctorDAO;
import javafx.collections.FXCollections;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import model.*;

import model.User;

public class AdminDashboard {

    private User admin;

    // ✅ PROPER CONSTRUCTOR
    public AdminDashboard(User admin) {
        this.admin = admin;
    }

    public void show(Stage stage) {

        // ================= PATIENT FIELDS =================
        TextField pName = new TextField();
        pName.setPromptText("Patient Name");

        TextField pAge = new TextField();
        pAge.setPromptText("Age");

        TextField pGender = new TextField();
        pGender.setPromptText("Gender");

        TextField pPhone = new TextField();
        pPhone.setPromptText("Phone");

        TextField pUserId = new TextField();
        pUserId.setPromptText("User ID");

        Button addPatientBtn = new Button("Add Patient");

        TableView<Patient> patientTable = new TableView<>();

        // ================= DOCTOR FIELDS =================
        TextField dName = new TextField();
        dName.setPromptText("Doctor Name");

        TextField dSpec = new TextField();
        dSpec.setPromptText("Specialization");

        TextField dSchedule = new TextField();
        dSchedule.setPromptText("Schedule");

        Button addDoctorBtn = new Button("Add Doctor");

        TableView<Doctor> doctorTable = new TableView<>();

        Label msg = new Label();

        // ======================================================
        // PATIENT TABLE
        // ======================================================
        TableColumn<Patient, Integer> pid = new TableColumn<>("ID");
        pid.setCellValueFactory(new PropertyValueFactory<>("id"));

        TableColumn<Patient, String> pname = new TableColumn<>("Name");
        pname.setCellValueFactory(new PropertyValueFactory<>("name"));

        TableColumn<Patient, Integer> page = new TableColumn<>("Age");
        page.setCellValueFactory(new PropertyValueFactory<>("age"));

        TableColumn<Patient, String> pgender = new TableColumn<>("Gender");
        pgender.setCellValueFactory(new PropertyValueFactory<>("gender"));

        TableColumn<Patient, String> pphone = new TableColumn<>("Phone");
        pphone.setCellValueFactory(new PropertyValueFactory<>("phone"));

        patientTable.getColumns().addAll(pid, pname, page, pgender, pphone);

        // ======================================================
        // DOCTOR TABLE
        // ======================================================
        TableColumn<Doctor, Integer> did = new TableColumn<>("ID");
        did.setCellValueFactory(new PropertyValueFactory<>("id"));

        TableColumn<Doctor, String> dname = new TableColumn<>("Name");
        dname.setCellValueFactory(new PropertyValueFactory<>("name"));

        TableColumn<Doctor, String> dspec = new TableColumn<>("Specialization");
        dspec.setCellValueFactory(new PropertyValueFactory<>("specialization"));

        TableColumn<Doctor, String> dschedule = new TableColumn<>("Schedule");
        dschedule.setCellValueFactory(new PropertyValueFactory<>("schedule"));

        doctorTable.getColumns().addAll(did, dname, dspec, dschedule);

        // ================= LOAD DATA =================
        patientTable.setItems(FXCollections.observableArrayList(
                PatientDAO.getAllPatients()
        ));

        doctorTable.setItems(FXCollections.observableArrayList(
                DoctorDAO.getAllDoctors()
        ));

        // ================= ADD PATIENT =================
        addPatientBtn.setOnAction(e -> {

            try {
                Patient p = new Patient(
                        0,
                        pName.getText(),
                        Integer.parseInt(pAge.getText()),
                        pGender.getText(),
                        pPhone.getText(),
                        Integer.parseInt(pUserId.getText())
                );

                PatientDAO.addPatient(p);

                msg.setText("Patient added");

                patientTable.setItems(FXCollections.observableArrayList(
                        PatientDAO.getAllPatients()
                ));

            } catch (Exception ex) {
                msg.setText("Invalid patient input");
                ex.printStackTrace();
            }
        });

        // ================= ADD DOCTOR =================
        addDoctorBtn.setOnAction(e -> {

            try {
                Doctor d = new Doctor(
                        0,
                        dName.getText(),
                        dSpec.getText(),
                        dSchedule.getText(),
                        admin.getId()
                );

                DoctorDAO.addDoctor(d);

                msg.setText("Doctor added");

                doctorTable.setItems(FXCollections.observableArrayList(
                        DoctorDAO.getAllDoctors()
                ));

            } catch (Exception ex) {
                msg.setText("Invalid doctor input");
                ex.printStackTrace();
            }
        });

        // ================= LAYOUT =================
        VBox root = new VBox(10,

                new Label("=== PATIENT MANAGEMENT ==="),
                pName, pAge, pGender, pPhone, pUserId,
                addPatientBtn,
                patientTable,

                new Label("=== DOCTOR MANAGEMENT ==="),
                dName, dSpec, dSchedule,
                addDoctorBtn,
                doctorTable,

                msg
        );

        Scene scene = new Scene(root, 900, 700);
        stage.setScene(scene);
        stage.setTitle("Admin Dashboard");
        stage.show();
    }
}