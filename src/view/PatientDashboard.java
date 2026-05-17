package view;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import model.User;

public class PatientDashboard {

    private User currentUser;

    public PatientDashboard(User user) {
        this.currentUser = user;
    }

    public void show(Stage stage) {

        Label welcome = new Label("Welcome Patient: " + currentUser.getUsername());
        Label role = new Label("Role: PATIENT");

        Button appointmentBtn = new Button("Book / View Appointments");

        appointmentBtn.setOnAction(e -> {
            new AppointmentView(currentUser).show(stage);
        });

        VBox root = new VBox(15, welcome, role, appointmentBtn);
        Scene scene = new Scene(root, 500, 350);

        stage.setScene(scene);
        stage.setTitle("Patient Dashboard");
        stage.show();
    }
}