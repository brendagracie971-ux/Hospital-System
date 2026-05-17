package view;

import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import model.User;

public class MainDashboard {

    private final User user;
    private BorderPane root;

    public MainDashboard(User user) {
        this.user = user;
    }

    public void show(Stage stage) {

        root = new BorderPane();

        root.setLeft(createSidebar());
        root.setTop(createTopBar());
        root.setCenter(createDefaultHome());

        Scene scene = new Scene(root, 1000, 650);

        // FIXED CSS LOADING (IMPORTANT)
        scene.getStylesheets().add(
                getClass().getResource("/view/style.css").toExternalForm()
        );

        stage.setScene(scene);
        stage.setTitle("Health System Dashboard");
        stage.show();
    }

    private VBox createSidebar() {

        Button patientsBtn = new Button("Patients");
        Button doctorsBtn = new Button("Doctors");
        Button appointmentsBtn = new Button("Appointments");

        patientsBtn.setMaxWidth(Double.MAX_VALUE);
        doctorsBtn.setMaxWidth(Double.MAX_VALUE);
        appointmentsBtn.setMaxWidth(Double.MAX_VALUE);

        // APPLY SIDEBAR STYLE CLASS
        VBox box = new VBox(15, patientsBtn, doctorsBtn, appointmentsBtn);
        box.getStyleClass().add("sidebar");

        // NAVIGATION (CENTER SWITCHING)
        patientsBtn.setOnAction(e -> root.setCenter(createModule("Patients Module")));
        doctorsBtn.setOnAction(e -> root.setCenter(createModule("Doctors Module")));
        appointmentsBtn.setOnAction(e -> root.setCenter(createModule("Appointments Module")));

        return box;
    }

    private HBox createTopBar() {

        Label title = new Label("Health Assistance System");
        Label userLabel = new Label("Logged in as: " + user.getUsername());

        title.getStyleClass().add("title");

        HBox top = new HBox(20, title, userLabel);
        top.getStyleClass().add("topbar");

        return top;
    }

    private VBox createDefaultHome() {

        Label welcome = new Label("Welcome, " + user.getUsername());
        welcome.getStyleClass().add("title");

        VBox box = new VBox(10, welcome);
        box.getStyleClass().add("card");

        return box;
    }

    private VBox createModule(String name) {

        Label label = new Label(name);
        label.getStyleClass().add("title");

        VBox box = new VBox(10, label);
        box.getStyleClass().add("card");

        return box;
    }
}