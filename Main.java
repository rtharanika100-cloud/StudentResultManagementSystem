import java.util.Scanner;
public class Main {
public static void main(String[] args) {
Scanner scanner = new Scanner(System.in);
ResultSystem system = new ResultSystem();
    while (true) {
        System.out.println("\n--- Student Result Management System ---");
        System.out.println("1. Add Student");
        System.out.println("2. Add Marks");
        System.out.println("3. View All Records");
        System.out.println("4. Exit");
        System.out.print("Enter your choice: ");
        int choice = scanner.nextInt();
        if (choice == 4) {
            System.out.println("Thank you!");
            break;
        }
        switch (choice) {
            case 1:
                System.out.print("Enter ID: ");
                int id = scanner.nextInt();
                scanner.nextLine();
                System.out.print("Enter Name: ");
                String name = scanner.nextLine();
                system.addStudent(new Student(name, id));
                break;
            case 2:
                System.out.print("Enter Student ID: ");
                int sId = scanner.nextInt();
                Student student = system.findStudent(sId);
                if (student != null) {
                    scanner.nextLine();
                    System.out.print("Enter Subject: ");
                    String subject = scanner.nextLine();
                    System.out.print("Enter Mark: ");
                    int mark = scanner.nextInt();
                    student.addMark(subject, mark);
                    System.out.println("Mark added successfully!");
                } else {
                    System.out.println("Student not found!");
                }
                break;
            case 3:
                system.displayAll();
                break;
            default:
                System.out.println("Invalid choice!");
        }
    }
    scanner.close();
}
}

