import java.util.HashMap;
import java.util.Map;

class Student extends Person {
private Map<String, Integer> marks = new HashMap<>();
public Student(String name, int id) {
    super(name, id);
}

public void addMark(String subject, int mark) {
    marks.put(subject, mark);
}

public Map<String, Integer> getMarks() {
    return marks;
}

public double calculateAverage() {
    if (marks.isEmpty()) return 0.0;

    int total = 0;
    for (int mark : marks.values()) {
        total += mark;
    }
    return (double) total / marks.size();
}

public String calculateGrade() {
    if (marks.isEmpty()) return "N/A";

    double avg = calculateAverage();

    if (avg >= 90) return "A+";
    else if (avg >= 80) return "A";
    else if (avg >= 70) return "B";
    else if (avg >= 60) return "C";
    else if (avg >= 50) return "D";
    else return "F (Fail)";
}

@Override
public void displayDetails() {
    System.out.println("\nID: " + getId() + " | Name: " + getName());
    System.out.println("Marks: " + marks);
    System.out.printf("Average: %.2f\n", calculateAverage());
    System.out.println("Grade: " + calculateGrade());
}

}

