package ku.cs.models;

import java.util.ArrayList; //test

public class StudentList {
    private ArrayList<Student> students;

    public StudentList() {
        students = new ArrayList<>();
    }

    public void addNewStudent(String id, String name) {
        id = id.trim();
        name = name.trim();
        if (!id.equals("") && !name.equals("")) {
            Student exist = findStudentById(id);
            if (exist == null) {
                students.add(new Student(id.trim(), name.trim()));
            }
        }
    }
    public void addNewStudent(String id, String name, double score) {
        id = id.trim();
        name = name.trim();
        if (!id.equals("") && !name.equals("")) {
            Student exist = findStudentById(id);
            if (exist == null) {
                students.add(new Student(id, name, score));
            }
        }
    }

    public Student findStudentById(String id) {
        // for singular in plural
        // for item in list
        for (Student student : students) {
            if (student.isId(id)) {
                return student;
            }
        }
        return null;
    }

    public StudentList filterById(String id){
        StudentList filterList = new StudentList();
        for (Student student : students){
            if (student.isIdContains(id)){
                filterList.students.add(student);
            }
        }
        return filterList;
    }
    public StudentList filterByName(String name){
        StudentList filterList = new StudentList();
        for (Student student : students){
            if (student.isNameContains(name)){
                filterList.students.add(student);
            }
        }
        return filterList;
    }
    public void giveScoreToId(String id, double score) {
        Student exist = findStudentById(id);
        if (exist != null) {
            exist.addScore(score); //if(score > 0) exist.setScore(exist.getScore()+score)
        }
    }

    public String viewGradeOfId(String id) {
        Student exist = findStudentById(id);
        if (exist != null) {
            return exist.grade(); // return exist.getScore()>=90? "A": exist.getScore() >= 87? "B+": exist.getScore()
        }
        return null;
    }

    public ArrayList<Student> getStudents() {
        return students;
    }
}