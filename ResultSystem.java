import java.util.ArrayList;
import java.util.List;
class ResultSystem {
private List<Student> studentList = new ArrayList<>();
public void addStudent(Student student) {
    studentList.add(student);
    System.out.println("Student added successfully!");
}

public Student findStudent(int id) {
    for (Student s : studentList) {
        if (s.getId() == id) {
            return s;
        }
    }
    return null;
}

public void displayAll() {
    if (studentList.isEmpty()) {
        System.out.println("No students found.");
        return;
    }

    for (Student s : studentList) {
        s.displayDetails();
    }
}
}

