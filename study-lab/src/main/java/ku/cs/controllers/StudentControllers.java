package ku.cs.controllers;


import javafx.fxml.FXML;
import javafx.scene.control.Label;
import ku.cs.models.Student;
import ku.cs.services.FXRouter;

import java.io.IOException;

public class StudentControllers {
    @FXML
    private Label nameLabel;
    @FXML
    private Label idLabel;
    @FXML
    private Label scoreLabel;

    @FXML
    public void initialize(){
        Student student = new Student("6710400000", "Zack");
        student.addScore(45.100);

        nameLabel.setText("Hello World");
    }
    private void showStudent(Student student){
        nameLabel.setText(student.getName());
        idLabel.setText(student.getId());
        scoreLabel.setText(String.format("%.2f", student.getScore()));
    }
    @FXML
    protected void onBackButtonCLick(){
        try {
            FXRouter.goTo("Hello");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
