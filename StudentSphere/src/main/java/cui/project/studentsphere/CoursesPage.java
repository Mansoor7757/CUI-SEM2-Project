package cui.project.studentsphere;

import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class CoursesPage {

    public void show(Stage stage) {

        GridPane layout = new GridPane();

        Label title =new Label("COURSES");

        CheckBox oop = new CheckBox("OOP");
        CheckBox dsa = new CheckBox("DSA");
        CheckBox db = new CheckBox("DB");

        Button save = new Button("Save");
        Button back = new Button("Back");

        layout.setVgap(10);
        layout.setPadding(new Insets(20));
        layout.setAlignment(Pos.CENTER);

        layout.add(title,0,0);
        layout.add(oop, 0, 1);
        layout.add(dsa, 0, 2);
        layout.add(db, 0, 3);

        layout.add(save, 0, 4);
        layout.add(back, 0, 5);

        save.setOnAction(e -> {

            Student s = StudentDB.currentStudent;
            s.getCourses().clear();

            if(oop.isSelected()) s.addCourse("OOP");
            if(dsa.isSelected()) s.addCourse("DSA");
            if(db.isSelected()) s.addCourse("DB");

            System.out.println("Courses: " + s.getCourses());
        });

        back.setOnAction(e -> new Dashboard().show(stage));

        stage.setScene(new Scene(layout, 300, 250));
        stage.setTitle("Courses");
        title.setFont(new Font("Times New Roman",18));
    }
}