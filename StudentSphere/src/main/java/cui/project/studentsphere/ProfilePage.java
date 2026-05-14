package cui.project.studentsphere;

import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class ProfilePage {

    public void show(Stage stage) {

        GridPane layout = new GridPane();

        layout.setVgap(10);
        layout.setPadding(new Insets(20));
        layout.setAlignment(Pos.CENTER);

        Student s = StudentDB.currentStudent;

        Label title=new Label("PROFILE");
        layout.add(title,0,0,2,1);

        layout.add(new Label("NAME: " + s.getName()), 0, 1);
        layout.add(new Label("EMAIL: " + s.getEmail()), 0, 2);

        Button backBtn = new Button("Back");

        layout.add(backBtn, 0, 3);

        backBtn.setOnAction(e -> {
            Dashboard dashboard = new Dashboard();
            dashboard.show(stage);
        });

        stage.setScene(new Scene(layout, 300, 200));
        stage.setTitle("Profile");
        title.setFont(new Font("Times New Roman",18));
    }
}