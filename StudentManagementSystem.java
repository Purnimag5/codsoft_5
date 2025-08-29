import java.util.ArrayList;
import java.util.Scanner;

class Student {
    private String name;
    private String rollNo;
    private String grade;

    public Student(String name, String rollNo, String grade) {
        this.name = name;
        this.rollNo = rollNo;
        this.grade = grade;
    }

    public String getName() { return name; }
    public String getRollNo() { return rollNo; }
    public String getGrade() { return grade; }
}

public class StudentManagementSystem {
    private ArrayList<Student> students;
    private Scanner scanner;

    public StudentManagementSystem() {
        students = new ArrayList<>();
        scanner = new Scanner(System.in);
    }

    // Add Student
    private void addStudent() {
        System.out.print("Enter Name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Enter Roll No: ");
        String roll = scanner.nextLine().trim();

        System.out.print("Enter Grade: ");
        String grade = scanner.nextLine().trim();

        if (name.isEmpty() || roll.isEmpty() || grade.isEmpty()) {
            System.out.println(" All fields are required!");
            return;
        }

        students.add(new Student(name, roll, grade));
        System.out.println("Student added successfully!");
    }

    // Remove Student
    private void removeStudent() {
        System.out.print("Enter Roll No of Student to Remove: ");
        String roll = scanner.nextLine().trim();

        Student toRemove = null;
        for (Student s : students) {
            if (s.getRollNo().equalsIgnoreCase(roll)) {
                toRemove = s;
                break;
            }
        }
        if (toRemove != null) {
            students.remove(toRemove);
            System.out.println("Student removed successfully!");
        } else {
            System.out.println(" Student not found!");
        }
    }

    // Search Student
    private void searchStudent() {
        System.out.print("Enter Roll No to Search: ");
        String roll = scanner.nextLine().trim();

        for (Student s : students) {
            if (s.getRollNo().equalsIgnoreCase(roll)) {
                System.out.println(" Student Found:");
                System.out.println("Name: " + s.getName());
                System.out.println("Roll No: " + s.getRollNo());
                System.out.println("Grade: " + s.getGrade());
                return;
            }
        }
        System.out.println(" Student not found!");
    }

    // Display All Students
    private void displayAllStudents() {
        if (students.isEmpty()) {
            System.out.println(" No students to display.");
            return;
        }
        System.out.println("\n Student List:");
        System.out.printf("%-20s %-10s %-10s%n", "Name", "Roll No", "Grade");
        System.out.println("---------------------------------------------");
        for (Student s : students) {
            System.out.printf("%-20s %-10s %-10s%n", s.getName(), s.getRollNo(), s.getGrade());
        }
    }

    // Menu
    public void start() {
        while (true) {
            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. Remove Student");
            System.out.println("3. Search Student");
            System.out.println("4. Display All Students");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println(" Invalid input! Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> removeStudent();
                case 3 -> searchStudent();
                case 4 -> displayAllStudents();
                case 5 -> {
                    System.out.println("Exiting... Thank you!");
                    return;
                }
                default -> System.out.println(" Invalid choice! Try again.");
            }
        }
    }

    public static void main(String[] args) {
        new StudentManagementSystem().start();
    }
}
