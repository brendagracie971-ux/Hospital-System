package view;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import model.User;

public class DoctorDashboard {

    private User currentUser;

    public DoctorDashboard(User user) {
        this.currentUser = user;
    }

    public void show(Stage stage) {

        Label welcome = new Label("Welcome Doctor: " + currentUser.getUsername());
        Label role = new Label("Role: DOCTOR");

        Button appointmentsBtn = new Button("View Today's Appointments");

        appointmentsBtn.setOnAction(e -> {
            new AppointmentView(currentUser).show(stage);
        });

        VBox root = new VBox(15, welcome, role, appointmentsBtn);
        Scene scene = new Scene(root, 500, 350);

        stage.setScene(scene);
        stage.setTitle("Doctor Dashboard");
        stage.show();
    }
}