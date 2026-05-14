package cui.project.studentsphere;

import java.util.ArrayList;

public class Student {

    private String name;
    private String email;
    private ArrayList<String> courses;

    public Student(String name, String email) {
        this.name = name;
        this.email = email;
        this.courses = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public ArrayList<String> getCourses() {
        return courses;
    }

    public void addCourse(String course) {
        courses.add(course);
    }
}