package view;

import database.AppointmentDAO;
import javafx.collections.FXCollections;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import model.Appointment;
import model.User;

public class DoctorDashboard {

    private User currentUser;
    private VBox root; // now used for view switching

    public DoctorDashboard(User user) {
        this.currentUser = user;
    }

    public void show(Stage stage) {

        Label welcome = new Label("Welcome Doctor: " + currentUser.getUsername());
        Label role = new Label("Role: DOCTOR");

        Button appointmentsBtn = new Button("View Today's Appointments");

        // APPLY STYLE ONLY
        welcome.getStyleClass().add("doctor-title");
        role.getStyleClass().add("label");
        appointmentsBtn.getStyleClass().add("doctor-button");

        appointmentsBtn.setOnAction(e -> {
            showAppointmentsView();
        });

        root = new VBox(15, welcome, role, appointmentsBtn);

        Scene scene = new Scene(root, 500, 350);
        scene.getStylesheets().add(getClass().getResource("/view/style.css").toExternalForm());

        stage.setScene(scene);
        stage.setTitle("Doctor Dashboard");
        stage.show();
    }

    // ================= APPOINTMENTS VIEW =================
    private void showAppointmentsView() {

        TableView<Appointment> table = new TableView<>();
        table.getStyleClass().add("doctor-table");

        TableColumn<Appointment, Integer> id = new TableColumn<>("ID");
        id.setCellValueFactory(new PropertyValueFactory<>("id"));

        TableColumn<Appointment, String> patient = new TableColumn<>("Patient");
        patient.setCellValueFactory(new PropertyValueFactory<>("patientName"));

        TableColumn<Appointment, String> time = new TableColumn<>("Time");
        time.setCellValueFactory(new PropertyValueFactory<>("appointmentTime"));

        TableColumn<Appointment, String> status = new TableColumn<>("Status");
        status.setCellValueFactory(new PropertyValueFactory<>("status"));

        table.getColumns().addAll(id, patient, time, status);

        Button loadBtn = new Button("Load Appointments");
        loadBtn.getStyleClass().add("doctor-button");

        loadBtn.setOnAction(e -> {
            table.setItems(FXCollections.observableArrayList(
                    AppointmentDAO.getAllAppointments()
            ));
        });

        VBox view = new VBox(15,
                new Label("Today's Appointments"),
                loadBtn,
                table
        );

        view.getStyleClass().add("doctor-card");

        // 🔥 THIS IS THE KEY: replace current content
        root.getChildren().setAll(view);
    }
}