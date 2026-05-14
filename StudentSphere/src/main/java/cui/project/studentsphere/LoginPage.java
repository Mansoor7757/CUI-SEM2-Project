package cui.project.studentsphere;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class LoginPage {

    public void show(Stage stage) {

        GridPane loginLayout = new GridPane();

        loginLayout.setHgap(30);
        loginLayout.setVgap(15);
        loginLayout.setPadding(new Insets(20));
        loginLayout.setAlignment(Pos.CENTER);

        Label title = new Label("LOGIN PAGE");
        HBox titlebox = new HBox(title);
        titlebox.setAlignment(Pos.BASELINE_CENTER);

        Label emailLabel = new Label("Email:");
        Label passwordLabel = new Label("Password:");

        TextField emailField = new TextField();
        emailField.setPromptText("Enter Email");

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Enter Password");

        Button loginButton = new Button("Login");
        Button signupButton = new Button("Create Account");
        Button forgotButton = new Button("Forgot Password");

        loginLayout.add(titlebox, 0, 0, 2,1);

        loginLayout.add(emailLabel, 0, 1);
        loginLayout.add(emailField, 1, 1);

        loginLayout.add(passwordLabel, 0, 2);
        loginLayout.add(passwordField, 1, 2);

        loginLayout.add(loginButton, 1, 3);
        loginLayout.add(signupButton, 1, 4);
        loginLayout.add(forgotButton, 1, 5);


        title.setFont(new Font("Times New Roman", 19));


        loginButton.setOnAction(e -> {

            if(emailField.getText().equals("admin") && passwordField.getText().equals("134")) {

                Student student = new Student("Shahid", "admin");

                StudentDB.students.add(student);

                StudentDB.currentStudent = student;

                System.out.println("Login Success");

                new Dashboard().show(stage);
            }else{
                System.out.println("Invalid Input");
            }
        });

        signupButton.setOnAction(e -> {

            SignupPage signupPage = new SignupPage();
            signupPage.show(stage);
        });

        forgotButton.setOnAction(e -> {

            ForgotPasswordPage forgotPasswordPage = new ForgotPasswordPage();
            forgotPasswordPage.show(stage);
        });


        Scene scene = new Scene(loginLayout, 400, 300);

        stage.setTitle("Login Page");
        stage.setResizable(false);
        stage.setScene(scene);
        stage.show();
    }
}