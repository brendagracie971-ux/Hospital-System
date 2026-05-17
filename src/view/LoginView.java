package view;

import database.UserDAO;
import model.User;
import util.Session;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class LoginView extends Application {

    @Override
    public void start(Stage stage) {

        Label title = new Label("Health Assistance System Login");

        TextField usernameField = new TextField();
        usernameField.setPromptText("Enter Username");

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Enter Password");

        Button loginBtn = new Button("Login");
        loginBtn.getStyleClass().add("login-button");
        
        Label message = new Label();

        loginBtn.setOnAction(e -> {

            String username = usernameField.getText();
            String password = passwordField.getText();

            UserDAO userDAO = new UserDAO();
            User user = userDAO.login(username, password);

            if (user != null) {

                if (user.getRole().equalsIgnoreCase("admin")) {
                    new AdminDashboard(user).show(stage);
                } else if (user.getRole().equalsIgnoreCase("doctor")) {
                    new DoctorDashboard(user).show(stage);
                } else {
                    new PatientDashboard(user).show(stage);
                }

            } else {
                message.setText("Invalid Username or Password");
            }
        });
        
        
        VBox card = new VBox(15, title, usernameField, passwordField, loginBtn, message);
        card.getStyleClass().add("login-card");

        VBox root = new VBox(card);
        root.setAlignment(Pos.CENTER);

        Scene scene = new Scene(root, 400, 300);
        
        scene.getStylesheets().add(
        	    getClass().getResource("style.css").toExternalForm()
        	);

        stage.setTitle("Login");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}