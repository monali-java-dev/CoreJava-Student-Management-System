
package app;

import java.io.IOException;
import java.util.Scanner;
import java.util.InputMismatchException;

import model.Student;
import model.Admin;

import service.StudentManager;
import service.StudentOperations;

import util.FileHandler;

import exception.DuplicateStudentException;
import exception.StudentNotFoundException;

public class Main {

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        // Student Manager
        StudentManager s = new StudentManager();

        // Polymorphism
        StudentOperations operations = s;

        FileHandler fh = new FileHandler();

        // Automatic Load Existing Records
        try {
            fh.loadStudents(s.getStudents());
        }
        catch (IOException e) {
            System.out.println("No previous student records found.");
        }

        int choice = 0;

        do {

            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");

            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student By ID");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Search By Course");
            System.out.println("7. Sort Students By Marks");
            System.out.println("8. Find Topper");
            System.out.println("9. Calculate Average Marks");
            System.out.println("10. Save Students");
            System.out.println("11. Load Students");
            System.out.println("12. Collection Demo");
            System.out.println("13. Search Student By Name");
            System.out.println("14. Search Using HashMap");
            System.out.println("15. Display Unique Courses");
            System.out.println("16. Sort Students By Name");
            System.out.println("17. Exit");

            System.out.println("Enter your choice:");

            // InputMismatchException
            try {
                choice = sc.nextInt();
            }
            catch (InputMismatchException e) {
                System.out.println("Please enter numbers only");
                sc.nextLine();
                continue;
            }

            switch (choice) {

                case 1:
                    try {
                        operations.addStudent(sc);
                    }
                    catch (DuplicateStudentException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 2:
                    operations.viewStudents();
                    break;

                case 3:
                    System.out.println("Enter Student ID:");
                    int searchId = sc.nextInt();

                    try {
                        operations.searchStudent(searchId);
                    }
                    catch (StudentNotFoundException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 4:
                    System.out.println("Enter Student ID:");
                    int updateId = sc.nextInt();

                    operations.updateStudent(updateId, sc);
                    break;

                case 5:
                    System.out.println("Enter Student ID:");
                    int deleteId = sc.nextInt();

                    operations.deleteStudent(deleteId);
                    break;

                case 6:
                    System.out.println("Enter Course:");
                    sc.nextLine();

                    String course = sc.nextLine();
                    s.searchStudentByCourse(course);
                    break;

                case 7:
                    s.sortStudentsByMarks();
                    break;

                case 8:
                    s.findTopper();
                    break;

                case 9:
                    s.calculateAverageMarks();
                    break;

                case 10:
                    try {
                        fh.saveStudents(s.getStudents());
                    }
                    catch (IOException e) {
                        System.out.println("File Error: " + e.getMessage());
                    }
                    break;

                case 11:
                    try {
                        s.getStudents().clear();
                        fh.loadStudents(s.getStudents());
                        s.viewStudents();
                    }
                    catch (IOException e) {
                        System.out.println("File Error: " + e.getMessage());
                    }
                    break;

                case 12:
                    s.collectionDemo();
                    break;

                case 13:
                    System.out.println("Enter Student Name:");
                    sc.nextLine();

                    String studentName = sc.nextLine();

                    s.searchStudent(studentName);
                    break;

                case 14:
                    System.out.println("Enter Student ID:");
                    int hashMapId = sc.nextInt();

                    s.searchUsingHashMap(hashMapId);
                    break;

                case 15:
                    s.displayUniqueCourses();
                    break;

                case 16:
                    s.sortStudentsByName();
                    break;

                case 17:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 17);

        sc.close();
    }
}
