package cui.project.studentsphere;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class SignupPage {

    public void show(Stage stage) {

        GridPane signupLayout = new GridPane();

        signupLayout.setHgap(10);
        signupLayout.setVgap(15);
        signupLayout.setPadding(new Insets(20));
        signupLayout.setAlignment(Pos.CENTER);

        Label title = new Label("SIGNUP PAGE");
        HBox titlebox = new HBox(title);
        titlebox.setAlignment(Pos.BASELINE_CENTER);

        Label nameLabel = new Label("Name:");
        Label emailLabel = new Label("Email:");
        Label passwordLabel = new Label("Password:");
        Label genderLabel = new Label("Gender:");

        TextField nameField = new TextField();
        nameField.setPromptText("Enter Name");
        TextField emailField = new TextField();
        emailField.setPromptText("Enter Email");
        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Enter Password");

        RadioButton male = new RadioButton("Male");
        RadioButton female = new RadioButton("Female");

        ToggleGroup group = new ToggleGroup();
        male.setToggleGroup(group);
        female.setToggleGroup(group);

        HBox genderBox = new HBox(10, male, female);

        Button signupButton = new Button("Signup");
        Button backButton = new Button("Back");

        signupLayout.add(titlebox, 0, 0, 2,1);

        signupLayout.add(nameLabel, 0, 1);
        signupLayout.add(nameField, 1, 1);

        signupLayout.add(emailLabel, 0, 2);
        signupLayout.add(emailField, 1, 2);

        signupLayout.add(passwordLabel, 0, 3);
        signupLayout.add(passwordField, 1, 3);

        signupLayout.add(genderLabel, 0, 4);
        signupLayout.add(genderBox, 1, 4);

        signupLayout.add(signupButton, 1, 5);
        signupLayout.add(backButton, 1, 6);

        title.setFont(new Font("Times New Roman", 19));

        signupButton.setOnAction(e -> {
            System.out.println("Account Created");
        });

        backButton.setOnAction(e -> {
            LoginPage loginPage = new LoginPage();
            loginPage.show(stage);
        });

        Scene scene = new Scene(signupLayout, 450, 300);

        stage.setTitle("Signup Page");
        stage.setScene(scene);
        stage.show();
    }
}