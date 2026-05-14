package cui.project.studentsphere;

import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class ResultPage {

    public void show(Stage stage) {

        GridPane layout = new GridPane();

        layout.setVgap(10);
        layout.setPadding(new Insets(20));
        layout.setAlignment(Pos.CENTER);

        Student s = StudentDB.currentStudent;

        Label title = new Label("RESULT");
        layout.add(title, 0, 0);

        int r = 1;
        for (String c : s.getCourses()) {
            Label marks = new Label(c + " = " + marks(c));
            layout.add(marks, 0, r++);
        }

        Button backButton = new Button("Back");

        layout.add(backButton, 0, r + 1);

        backButton.setOnAction(e -> {
            Dashboard dashboard = new Dashboard();
            dashboard.show(stage);
        });

        stage.setScene(new Scene(layout, 300, 250));
        stage.setTitle("Result");
        title.setFont(new Font("Times New Roman",18));
    }

    private String marks(String c) {
        if (c.equals("OOP"))
            return "85";
        if (c.equals("DSA"))
            return "78";
        if (c.equals("DB"))
            return "90";
        return "0";


    }
}