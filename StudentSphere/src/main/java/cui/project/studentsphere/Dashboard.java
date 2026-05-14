package cui.project.studentsphere;

import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class Dashboard {

    public void show(Stage stage) {

        GridPane layout = new GridPane();

        layout.setVgap(10);
        layout.setHgap(10);
        layout.setPadding(new Insets(20));
        layout.setAlignment(Pos.CENTER);

        Label title = new Label("DASHBOARD");
        HBox titlebox = new HBox(title);
        titlebox.setAlignment(Pos.BASELINE_CENTER);


        Button courses = new Button("Courses");
        Button result = new Button("Result");
        Button attendance = new Button("Attendance");
        Button profile = new Button("Profile");
        Button about = new Button("About");
        Button gpa = new Button("GPA");
        Button logout = new Button("Logout");
        GridPane.setHalignment(logout,HPos.CENTER);

        layout.add(titlebox,0,0,2,1);
        layout.add(courses, 0, 1);
        layout.add(result, 1, 1);
        layout.add(attendance, 0, 2);
        layout.add(profile, 1, 2);
        layout.add(about, 0, 3);
        layout.add(gpa, 1,3);
        layout.add(logout, 0, 4,2,1);

        courses.setOnAction(e -> new CoursesPage().show(stage));
        result.setOnAction(e -> new ResultPage().show(stage));
        attendance.setOnAction(e -> new AttendancePage().show(stage));
        profile.setOnAction(e -> new ProfilePage().show(stage));
        about.setOnAction(e -> new AboutPage().show(stage));
        logout.setOnAction(e -> new LoginPage().show(stage));
        gpa.setOnAction(e-> new GPAReport().show(stage));

        stage.setScene(new Scene(layout, 400, 300));
        stage.setTitle("Dashboard");
        stage.show();
        title.setFont(new Font("Times New Roman",18));
    }
}