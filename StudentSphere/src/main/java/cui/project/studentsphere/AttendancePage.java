package cui.project.studentsphere;

import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class AttendancePage {

    public void show(Stage stage) {

        GridPane layout = new GridPane();


        layout.setVgap(10);
        layout.setPadding(new Insets(20));
        layout.setAlignment(Pos.CENTER);

        Student s = StudentDB.currentStudent;


        Label title=new Label("ATTENDANCE");
        layout.add(title,0,0);

        int r = 1;

        for (String c : s.getCourses()) {
            layout.add(new Label(c + " = " + att(c)), 0, r++);
        }

        Button backBtn = new Button("Back");

        layout.add(backBtn, 0, r + 1);

        backBtn.setOnAction(e -> {
            Dashboard dashboard = new Dashboard();
            dashboard.show(stage);
        });

        stage.setScene(new Scene(layout, 300, 250));
        stage.setTitle("Attendance");
        title.setFont(new Font("Times New Roman",18));


    }

    private String att(String c) {
        if (c.equals("OOP")) return "90%";
        if (c.equals("DSA")) return "85%";
        if (c.equals("DB")) return "88%";
        return "0%";
    }
}