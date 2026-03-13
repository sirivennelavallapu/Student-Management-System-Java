import java.util.ArrayList;
import java.util.Scanner;

class Student {

    String id;
    String name;
    int age;
    String course;

    // Constructor
    Student(String id, String name, int age, String course) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.course = course;
    }

    // Display student details in table format
    void display() {
        System.out.printf("%-15s %-20s %-10d %-10s\n", id, name, age, course);
    }
}

public class StudentManagementSystem {

    public static void main(String[] args) {

        ArrayList<Student> students = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Update Student");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    sc.nextLine();

                    System.out.print("Enter ID: ");
                    String id = sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Course: ");
                    String course = sc.nextLine();

                    students.add(new Student(id, name, age, course));

                    System.out.println("Student added successfully!");
                    break;

                case 2:

                    if (students.isEmpty()) {
                        System.out.println("No student records found.");
                    } else {

                        System.out.println("----------------------------------------------------");
                        System.out.printf("%-15s %-20s %-10s %-10s\n", "ID", "Name", "Age", "Course");
                        System.out.println("----------------------------------------------------");

                        for (Student s : students) {
                            s.display();
                        }

                        System.out.println("----------------------------------------------------");
                    }

                    break;

                case 3:

                    sc.nextLine();
                    System.out.print("Enter Student ID to search: ");
                    String searchId = sc.nextLine();

                    boolean found = false;

                    for (Student s : students) {
                        if (s.id.equals(searchId)) {

                            System.out.println("Student Found:");
                            System.out.println("ID: " + s.id);
                            System.out.println("Name: " + s.name);
                            System.out.println("Age: " + s.age);
                            System.out.println("Course: " + s.course);

                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Student not found.");
                    }

                    break;

                case 4:

                    sc.nextLine();
                    System.out.print("Enter Student ID to delete: ");
                    String deleteId = sc.nextLine();

                    boolean removed = false;

                    for (Student s : students) {
                        if (s.id.equals(deleteId)) {
                            students.remove(s);
                            removed = true;
                            System.out.println("Student deleted successfully.");
                            break;
                        }
                    }

                    if (!removed) {
                        System.out.println("Student not found.");
                    }

                    break;

                case 5:

                    sc.nextLine();
                    System.out.print("Enter Student ID to update: ");
                    String updateId = sc.nextLine();

                    boolean updated = false;

                    for (Student s : students) {

                        if (s.id.equals(updateId)) {

                            System.out.print("Enter New Name: ");
                            s.name = sc.nextLine();

                            System.out.print("Enter New Age: ");
                            s.age = sc.nextInt();
                            sc.nextLine();

                            System.out.print("Enter New Course: ");
                            s.course = sc.nextLine();

                            System.out.println("Student updated successfully!");

                            updated = true;
                            break;
                        }
                    }

                    if (!updated) {
                        System.out.println("Student not found.");
                    }

                    break;

                case 6:
                    System.out.println("Exiting program...");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}