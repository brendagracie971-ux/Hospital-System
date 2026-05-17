package view;

import database.DoctorDAO;
import database.PatientDAO;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import model.*;

public class AdminDashboard {

    private User admin;
    private BorderPane root;

    public AdminDashboard(User admin) {
        this.admin = admin;
    }

    public void show(Stage stage) {
        root = new BorderPane();

        root.setTop(createTopBar());
        root.setLeft(createSidebar());
        root.setCenter(createDashboardHome());

        Scene scene = new Scene(root, 1100, 700);
        scene.getStylesheets().add(
                getClass().getResource("/view/style.css").toExternalForm()
        );

        stage.setScene(scene);
        stage.setTitle("Admin Dashboard");
        stage.show();
    }

    private HBox createTopBar() {
        Label title = new Label("ADMIN CONTROL PANEL");
        Label userLabel = new Label("Logged in as: " + admin.getUsername());

        HBox top = new HBox(20, title, userLabel);
        top.getStyleClass().add("admin-topbar");
        return top;
    }

    private VBox createSidebar() {
        Button homeBtn = new Button("Dashboard");
        Button patientBtn = new Button("Patients");
        Button doctorBtn = new Button("Doctors");

        homeBtn.setMaxWidth(Double.MAX_VALUE);
        patientBtn.setMaxWidth(Double.MAX_VALUE);
        doctorBtn.setMaxWidth(Double.MAX_VALUE);

        VBox box = new VBox(15, homeBtn, patientBtn, doctorBtn);
        box.getStyleClass().add("admin-sidebar");

        homeBtn.setOnAction(e -> root.setCenter(createDashboardHome()));
        patientBtn.setOnAction(e -> root.setCenter(createPatientModule()));
        doctorBtn.setOnAction(e -> root.setCenter(createDoctorModule()));

        return box;
    }

    private VBox createDashboardHome() {
        Label welcome = new Label("Welcome Admin, " + admin.getUsername());
        welcome.getStyleClass().add("title");

        VBox box = new VBox(15, welcome);
        box.getStyleClass().add("admin-card");
        box.setPadding(new Insets(20));
        return box;
    }

    private VBox createPatientModule() {
        TextField pName = new TextField();
        pName.setPromptText("Enter patient name");

        TextField pAge = new TextField();
        pAge.setPromptText("Enter age");

        TextField pGender = new TextField();
        pGender.setPromptText("Enter gender");

        TextField pPhone = new TextField();
        pPhone.setPromptText("Enter phone number");

        TextField pUserId = new TextField();
        pUserId.setPromptText("Enter linked user ID");

        Button addBtn = new Button("Add Patient");
        addBtn.getStyleClass().add("admin-button");

        TableView<Patient> table = new TableView<>();
        table.getStyleClass().add("admin-table");

        TableColumn<Patient, Integer> id = new TableColumn<>("ID");
        id.setCellValueFactory(new PropertyValueFactory<>("id"));

        TableColumn<Patient, String> name = new TableColumn<>("Name");
        name.setCellValueFactory(new PropertyValueFactory<>("name"));

        TableColumn<Patient, Integer> age = new TableColumn<>("Age");
        age.setCellValueFactory(new PropertyValueFactory<>("age"));

        TableColumn<Patient, String> gender = new TableColumn<>("Gender");
        gender.setCellValueFactory(new PropertyValueFactory<>("gender"));

        TableColumn<Patient, String> contact = new TableColumn<>("Contact");
        contact.setCellValueFactory(new PropertyValueFactory<>("contact"));

        table.getColumns().addAll(id, name, age, gender, contact);
        table.setItems(FXCollections.observableArrayList(PatientDAO.getAllPatients()));

        addBtn.setOnAction(e -> {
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
                table.setItems(FXCollections.observableArrayList(PatientDAO.getAllPatients()));
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        VBox form = new VBox(10,
                new Label("Add Patient"),
                pName, pAge, pGender, pPhone, pUserId, addBtn
        );
        form.getStyleClass().add("admin-card");

        VBox tableContainer = new VBox(table);
        tableContainer.getStyleClass().add("admin-card");

        VBox module = new VBox(20, form, tableContainer);
        module.setPadding(new Insets(20));
        return module;
    }

    private VBox createDoctorModule() {
        TextField dName = new TextField();
        dName.setPromptText("Enter doctor name");

        TextField dSpec = new TextField();
        dSpec.setPromptText("Enter specialization");

        TextField dSchedule = new TextField();
        dSchedule.setPromptText("Enter schedule");

        Button addBtn = new Button("Add Doctor");
        addBtn.getStyleClass().add("admin-button");

        TableView<Doctor> table = new TableView<>();
        table.getStyleClass().add("admin-table");

        TableColumn<Doctor, Integer> id = new TableColumn<>("ID");
        id.setCellValueFactory(new PropertyValueFactory<>("id"));

        TableColumn<Doctor, String> name = new TableColumn<>("Name");
        name.setCellValueFactory(new PropertyValueFactory<>("name"));

        TableColumn<Doctor, String> spec = new TableColumn<>("Specialization");
        spec.setCellValueFactory(new PropertyValueFactory<>("specialization"));

        TableColumn<Doctor, String> schedule = new TableColumn<>("Schedule");
        schedule.setCellValueFactory(new PropertyValueFactory<>("schedule"));

        table.getColumns().addAll(id, name, spec, schedule);
        table.setItems(FXCollections.observableArrayList(DoctorDAO.getAllDoctors()));

        addBtn.setOnAction(e -> {
            try {
                Doctor d = new Doctor(
                        0,
                        dName.getText(),
                        dSpec.getText(),
                        dSchedule.getText(),
                        admin.getId()
                );

                DoctorDAO.addDoctor(d);
                table.setItems(FXCollections.observableArrayList(DoctorDAO.getAllDoctors()));
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        VBox form = new VBox(10,
                new Label("Add Doctor"),
                dName, dSpec, dSchedule, addBtn
        );
        form.getStyleClass().add("admin-card");

        VBox tableContainer = new VBox(table);
        tableContainer.getStyleClass().add("admin-card");

        VBox module = new VBox(20, form, tableContainer);
        module.setPadding(new Insets(20));
        return module;
    }
}
