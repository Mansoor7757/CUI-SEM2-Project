package cui.project.studentsphere;

import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class AboutPage {

    public void show(Stage stage) {

        GridPane layout = new GridPane();

        layout.setPadding(new Insets(20));
        layout.setVgap(10);
        layout.setAlignment(Pos.CENTER);

        Label title=new Label("Student Portal System");

        layout.add(title,0,0);
        layout.add(new Label("JavaFX Project"), 0, 1);
        layout.add(new Label("Developed by:"), 0, 2);
        layout.add(new Label("MUHAMMAD IBRAHIM (FA25-BSE-160)"),0,3);
        layout.add(new Label("RANA ZOHAIB MANSOOR (FA25-BSE-163)"),0,4);

        Button backBtn = new Button("Back");

        layout.add(backBtn, 0, 5);

        backBtn.setOnAction(e -> {
            Dashboard dashboard = new Dashboard();
            dashboard.show(stage);
        });

        stage.setScene(new Scene(layout, 400, 300));
        stage.setTitle("About");
        title.setFont(new Font("Times New Roman",18));
    }
}