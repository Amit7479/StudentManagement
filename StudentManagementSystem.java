import java.util.*;

class Student {
    String rollNo;
    String name;
    String course;

    Student(String rollNo, String name, String course) {
        this.rollNo = rollNo;
        this.name = name;
        this.course = course;
    }

    public String toString() {
        return "Roll No: " + rollNo + ", Name: " + name + ", Course: " + course;
    }
}

public class Main {
    static ArrayList<Student> students = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);

    public static void addStudent() {
        System.out.print("Enter Roll No: ");
        String rollNo = scanner.nextLine();
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Course: ");
        String course = scanner.nextLine();

        students.add(new Student(rollNo, name, course));
        System.out.println(" Student added successfully.");
    }

    public static void viewStudents() {
        if (students.isEmpty()) {
            System.out.println(" No students to display.");
            return;
        }
        System.out.println("\n--- Student List ---");
        for (Student s : students) {
            System.out.println(s);
        }
    }

    public static void searchStudent() {
        System.out.print("Enter Roll No to search: ");
        String rollNo = scanner.nextLine();
        boolean found = false;
        for (Student s : students) {
            if (s.rollNo.equals(rollNo)) {
                System.out.println(" Student Found: " + s);
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println(" Student not found.");
        }
    }

    public static void updateStudent() {
        System.out.print("Enter Roll No to update: ");
        String rollNo = scanner.nextLine();
        boolean found = false;
        for (Student s : students) {
            if (s.rollNo.equals(rollNo)) {
                System.out.print("Enter new name: ");
                s.name = scanner.nextLine();
                System.out.print("Enter new course: ");
                s.course = scanner.nextLine();
                System.out.println(" Student updated successfully.");
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println(" Student not found.");
        }
    }

    public static void deleteStudent() {
        System.out.print("Enter Roll No to delete: ");
        String rollNo = scanner.nextLine();
        boolean removed = students.removeIf(s -> s.rollNo.equals(rollNo));
        if (removed) {
            System.out.println(" Student deleted successfully.");
        } else {
            System.out.println(" Student not found.");
        }
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== Student Management System ===");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    addStudent();
                    break;
                case "2":
                    viewStudents();
                    break;
                case "3":
                    searchStudent();
                    break;
                case "4":
                    updateStudent();
                    break;
                case "5":
                    deleteStudent();
                    break;
                case "6":
                    System.out.println("Exiting... Thank you!");
                    return;
                default:
                    System.out.println(" Invalid choice. Please try again.");
            }
        }
    }
}