package view;

import database.AppointmentDAO;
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

public class PatientDashboard {

    private User currentUser;
    private BorderPane root;

    public PatientDashboard(User user) {
        this.currentUser = user;
    }

    public void show(Stage stage) {
        root = new BorderPane();

        root.setTop(createTopBar());
        root.setLeft(createSidebar());
        root.setCenter(createHome());

        Scene scene = new Scene(root, 1000, 650);
        scene.getStylesheets().add(
                getClass().getResource("/view/style.css").toExternalForm()
        );

        stage.setScene(scene);
        stage.setTitle("Patient Dashboard");
        stage.show();
    }

    private HBox createTopBar() {
        Label title = new Label("PATIENT PORTAL");
        Label userLabel = new Label("Logged in as: " + currentUser.getUsername());

        HBox top = new HBox(20, title, userLabel);
        top.getStyleClass().add("patient-topbar");
        return top;
    }

    private VBox createSidebar() {
        Button homeBtn = new Button("Home");
        Button viewBtn = new Button("My Appointments");
        Button bookBtn = new Button("Book Appointment");

        homeBtn.setMaxWidth(Double.MAX_VALUE);
        viewBtn.setMaxWidth(Double.MAX_VALUE);
        bookBtn.setMaxWidth(Double.MAX_VALUE);

        VBox box = new VBox(15, homeBtn, viewBtn, bookBtn);
        box.getStyleClass().add("patient-sidebar");

        homeBtn.setOnAction(e -> root.setCenter(createHome()));
        viewBtn.setOnAction(e -> root.setCenter(createAppointmentsView()));
        bookBtn.setOnAction(e -> root.setCenter(createBookAppointmentView()));

        return box;
    }

    private VBox createHome() {
        Label welcome = new Label("Welcome to your Health Portal");
        welcome.getStyleClass().add("title");

        VBox box = new VBox(15, welcome, new Label("Manage appointments and health activities"));
        box.getStyleClass().add("patient-card");
        box.setPadding(new Insets(20));
        return box;
    }

    private VBox createAppointmentsView() {
        TableView<Appointment> table = new TableView<>();
        table.getStyleClass().add("patient-table");

        TableColumn<Appointment, Integer> id = new TableColumn<>("ID");
        id.setCellValueFactory(new PropertyValueFactory<>("id"));

        TableColumn<Appointment, String> doctor = new TableColumn<>("Doctor");
        doctor.setCellValueFactory(new PropertyValueFactory<>("doctorName"));

        TableColumn<Appointment, String> time = new TableColumn<>("Time");
        time.setCellValueFactory(new PropertyValueFactory<>("appointmentTime"));

        TableColumn<Appointment, String> status = new TableColumn<>("Status");
        status.setCellValueFactory(new PropertyValueFactory<>("status"));

        table.getColumns().addAll(id, doctor, time, status);

        Button loadBtn = new Button("Load Appointments");
        loadBtn.getStyleClass().add("patient-button");
        loadBtn.setOnAction(e ->
                table.setItems(FXCollections.observableArrayList(AppointmentDAO.getAllAppointments()))
        );

        VBox box = new VBox(15, new Label("My Appointments"), loadBtn, table);
        box.getStyleClass().add("patient-card");
        box.setPadding(new Insets(20));
        return box;
    }

    private VBox createBookAppointmentView() {
        ComboBox<Doctor> doctorBox = new ComboBox<>();
        doctorBox.setItems(FXCollections.observableArrayList(DoctorDAO.getAllDoctors()));

        TextField timeField = new TextField();
        timeField.setPromptText("YYYY-MM-DD HH:MM");

        Button bookBtn = new Button("Book Appointment");
        bookBtn.getStyleClass().add("patient-button");

        Label msg = new Label();

        bookBtn.setOnAction(e -> {
            Patient p = PatientDAO.findByUserId(currentUser.getId());
            Doctor d = doctorBox.getValue();

            if (p == null || d == null) {
                msg.setText("Select doctor first");
                return;
            }

            boolean ok = AppointmentDAO.bookAppointment(
                    new Appointment(p.getId(), d.getId(), timeField.getText(), "BOOKED")
            );

            msg.setText(ok ? "Appointment booked successfully" : "Time conflict detected");
        });

        VBox box = new VBox(15,
                new Label("Book Appointment"),
                doctorBox,
                timeField,
                bookBtn,
                msg
        );
        box.getStyleClass().add("patient-card");
        box.setPadding(new Insets(20));
        return box;
    }
}
