package ku.cs.services;

import ku.cs.models.StudentList;

public class StudentListHardcodeDatasource implements Datasource<StudentList>{
    @Override
    public StudentList readData() {
        StudentList list = new StudentList();
        list.addNewStudent("6410400001", "First");
        list.addNewStudent("6410400002", "Second");
        list.addNewStudent("6410400003", "Third");
        list.addNewStudent("6410400004", "Fourth");
        list.addNewStudent("1234678899", "Teenoi");
        list.addNewStudent("1231313112", "Once");
        list.addNewStudent("64104123311", "Firsdft");
        list.addNewStudent("6411310002", "Secondsss");
        list.addNewStudent("642100003", "Thirdsss");
        list.addNewStudent("6122220004", "Fourthss");
        list.addNewStudent("1211178899", "Teenoiss");
        list.addNewStudent("12312222212", "Oncess");
        list.addNewStudent("12313132333", "juju");
        return list;
    }

    @Override
    public void writeData(StudentList data) {

    }
}
