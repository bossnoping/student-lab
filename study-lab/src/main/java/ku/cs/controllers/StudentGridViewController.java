package ku.cs.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import ku.cs.models.Student;
import ku.cs.models.StudentList;
import ku.cs.services.Datasource;
import ku.cs.services.FXComponent;
import ku.cs.services.StudentListFileDatasource;

public class StudentGridViewController {
    @FXML private ScrollPane studentListScrollPane;
    @FXML private ComboBox<String> filterComboBox;
    @FXML private TextField filterTextField;

    private Datasource<StudentList> datasource;
    private StudentList studentList;

    @FXML
    public void initialize() {
        datasource = new StudentListFileDatasource("data", "student-list.csv");
        studentList = datasource.readData();
        setupComboBox();
        showGrid(studentList);
    }
    private void setupComboBox(){
        filterComboBox.getItems().addAll("ID", "Name");
        filterComboBox.getSelectionModel().select("ID");
    }
    private void showGrid(StudentList studentList) {
        try {

            VBox vBox = new VBox();
            vBox.setSpacing(10);

            for (Student student : studentList.getStudents()) {
                FXComponent.addTo(vBox, "student-component", student);
            }

            studentListScrollPane.setContent(vBox);

            studentListScrollPane.setFitToWidth(true);
            studentListScrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
            studentListScrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    @FXML
    public void handleSearchButton(){
        String filterBy = filterComboBox.getValue();
        String filterText = filterTextField.getText();

        if (filterText.isBlank()){
            showGrid(studentList);
        } else {
            if (filterBy.equals("ID")){
                StudentList filteredList = studentList.filterById(filterText);
                showGrid(filteredList);
            } else if  (filterBy.equals("Name")){
                StudentList filteredList = studentList.filterByName(filterText);
                showGrid(filteredList);
            }
        }
    }
}