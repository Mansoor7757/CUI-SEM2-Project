package cui.project.studentsphere;

import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class GPAReport {

    public void show(Stage stage) {

        GridPane layout = new GridPane();

        layout.setVgap(10);
        layout.setPadding(new Insets(20));
        layout.setAlignment(Pos.CENTER);

        Student s = StudentDB.currentStudent;

        Label title= new Label("GPA REPORT");
        layout.add(title,0,0);

        int r = 1;
        double totalGpa = 0;
        int count = 0;

        for (String c : s.getCourses()) {

            int marks = getMarks(c);
            double gpa = calculateGPA(marks);

            layout.add(new Label(c + " = Marks: " + marks + " | GPA: " + gpa), 0, r++);

            totalGpa += gpa;
            count++;
        }

        double cgpa = (count == 0) ? 0 : totalGpa / count;

        layout.add(new Label("CGPA = " + String.format("%.2f", cgpa)), 0, r++);

        Button backBtn = new Button("Back");

        layout.add(backBtn, 0, r);

        backBtn.setOnAction(e -> {
            Dashboard dashboard = new Dashboard();
            dashboard.show(stage);
        });

        stage.setScene(new Scene(layout, 350, 300));
        stage.setTitle("GPA Report");
        title.setFont(new Font("Times New Roman",18));
    }


    private double calculateGPA(int marks) {

        if (marks >= 85) return 4.0;
        if (marks >= 80) return 3.7;
        if (marks >= 75) return 3.3;
        if (marks >= 70) return 3.0;
        if (marks >= 65) return 2.7;
        if (marks >= 60) return 2.3;

        return 0.0;
    }


    private int getMarks(String c) {
        if (c.equals("OOP")) return 85;
        if (c.equals("DSA")) return 78;
        if (c.equals("DB")) return 90;
        return 0;
    }
}