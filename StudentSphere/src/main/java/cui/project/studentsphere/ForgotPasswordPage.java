package cui.project.studentsphere;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class ForgotPasswordPage {

    public void show(Stage stage) {

        GridPane forgotLayout = new GridPane();

        forgotLayout.setHgap(10);
        forgotLayout.setVgap(15);
        forgotLayout.setPadding(new Insets(20));
        forgotLayout.setAlignment(Pos.CENTER);

        Label title = new Label("FORGOT PASSWORD");
        HBox titlebox = new HBox(title);
        titlebox.setAlignment(Pos.BASELINE_CENTER);

        Label emailLabel = new Label("Email:");

        TextField emailField = new TextField();
        emailField.setPromptText("Enter Email");

        Button resetButton = new Button("Reset Password");
        Button backButton = new Button("Back");

        forgotLayout.add(titlebox, 0, 0, 2,1);
        forgotLayout.add(emailLabel, 0, 1);
        forgotLayout.add(emailField, 1, 1);

        forgotLayout.add(resetButton, 1, 2);
        forgotLayout.add(backButton, 1, 3);

        title.setFont(new Font("Times New Roman", 19));

        resetButton.setOnAction(e -> {
            System.out.println("Password Reset Link Sent on your Email");
        });

        backButton.setOnAction(e -> {
            LoginPage loginPage = new LoginPage();
            loginPage.show(stage);
        });

        Scene scene = new Scene(forgotLayout, 400, 250);

        stage.setTitle("Forgot Password");
        stage.setScene(scene);
        stage.show();
    }
}