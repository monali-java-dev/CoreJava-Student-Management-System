
package service;

import java.util.Scanner;
import java.util.HashMap;
import java.util.HashSet;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Comparator;

import exception.StudentNotFoundException;
import exception.DuplicateStudentException;
import model.Student;

public class StudentManager implements StudentOperations {

    ArrayList<Student> s1 = new ArrayList<Student>();

    HashMap<Integer, String> students = new HashMap<>();

    HashSet<String> names = new HashSet<>();

    // Add Student
    @Override
    public void addStudent(Scanner sc) throws DuplicateStudentException {

        System.out.println("Enter Student ID:");
        int id = sc.nextInt();
        sc.nextLine();

        for (Student st : s1) {
            if (st.getStudent_Id() == id) {
                throw new DuplicateStudentException("Student ID already exists");
            }
        }

        System.out.println("Enter Name:");
        String name = sc.nextLine();

        System.out.println("Enter Email:");
        String email = sc.nextLine();

        System.out.println("Enter Mobile:");
        String mobile = sc.nextLine();

        System.out.println("Enter Course:");
        String course = sc.nextLine();

        System.out.println("Enter Marks:");
        int marks = sc.nextInt();
        sc.nextLine();

        if (marks < 0 || marks > 100) {
            System.out.println("Marks must be between 0 and 100");
            return;
        }

        System.out.println("Enter Address:");
        String address = sc.nextLine();

        Student s = new Student(id, course, marks,
                name, email, mobile, address);

        s1.add(s);

        System.out.println("Student added successfully");
    }

    // View Students Using Iterator
    @Override
    public void viewStudents() {

        if (s1.isEmpty()) {
            System.out.println("No students available");
            return;
        }

        Iterator<Student> itr = s1.iterator();

        while (itr.hasNext()) {

            Student s = itr.next();

            System.out.println("Student ID: " + s.getStudent_Id());
            System.out.println("Name: " + s.getName());
            System.out.println("Address: " + s.getAddress());
            System.out.println("Email: " + s.getEmail());
            System.out.println("Marks: " + s.getMarks());
            System.out.println("Mobile: " + s.getMobileno());
            System.out.println("Course: " + s.getCourse());

            System.out.println("----------------------");
        }
    }

    // Search Student By ID
    @Override
    public void searchStudent(int studentId)
            throws StudentNotFoundException {

        for (Student s : s1) {

            if (s.getStudent_Id() == studentId) {

                System.out.println("Student ID: " + s.getStudent_Id());
                System.out.println("Name: " + s.getName());
                System.out.println("Email: " + s.getEmail());
                System.out.println("Course: " + s.getCourse());
                System.out.println("Marks: " + s.getMarks());

                return;
            }
        }

        throw new StudentNotFoundException(
                "Student not found with ID: " + studentId);
    }

    // Method Overloading - Search Student By Name
    public void searchStudent(String studentName) {

        boolean found = false;

        for (Student s : s1) {

            if (s.getName().equalsIgnoreCase(studentName)) {

                System.out.println("Student ID: " + s.getStudent_Id());
                System.out.println("Name: " + s.getName());
                System.out.println("Course: " + s.getCourse());
                System.out.println("Marks: " + s.getMarks());

                found = true;
            }
        }

        if (!found) {
            System.out.println("Student not found");
        }
    }

    // Update Student
    @Override
    public void updateStudent(int studentId, Scanner sc) {

        for (Student s : s1) {

            if (s.getStudent_Id() == studentId) {

                System.out.println("Enter New Marks:");
                int marks = sc.nextInt();

                if (marks < 0 || marks > 100) {
                    System.out.println("Marks must be between 0 and 100");
                    return;
                }

                s.setMarks(marks);

                System.out.println("Student updated successfully");
                return;
            }
        }

        System.out.println("Student not found");
    }

    // Delete Student
    @Override
    public void deleteStudent(int studentId) {

        Iterator<Student> itr = s1.iterator();

        while (itr.hasNext()) {

            Student s = itr.next();

            if (s.getStudent_Id() == studentId) {

                itr.remove();

                System.out.println("Student deleted successfully");
                return;
            }
        }

        System.out.println("Student not found");
    }

    // Search Student By Course
    public void searchStudentByCourse(String course) {

        boolean found = false;

        for (Student s : s1) {

            if (s.getCourse().equalsIgnoreCase(course)) {

                System.out.println(s.getName());
                System.out.println(s.getMarks());

                found = true;
            }
        }

        if (!found) {
            System.out.println("No student found for this course");
        }
    }

    // Sort Students By Marks
    public void sortStudentsByMarks() {

        if (s1.isEmpty()) {
            System.out.println("No students available");
            return;
        }

        s1.sort(Comparator.comparingInt(Student::getMarks).reversed());

        for (Student s : s1) {
            System.out.println(s.getName() + " : " + s.getMarks());
        }
    }

    // Sort Students By Name
    public void sortStudentsByName() {

        if (s1.isEmpty()) {
            System.out.println("No students available");
            return;
        }

        s1.sort(Comparator.comparing(
                Student::getName,
                String.CASE_INSENSITIVE_ORDER));

        for (Student s : s1) {
            System.out.println(s.getName() + " : " + s.getStudent_Id());
        }
    }

    // Search Using HashMap
    public void searchUsingHashMap(int studentId) {

        HashMap<Integer, Student> studentMap = new HashMap<>();

        for (Student s : s1) {
            studentMap.put(s.getStudent_Id(), s);
        }

        Student student = studentMap.get(studentId);

        if (student != null) {

            System.out.println("Student ID: " + student.getStudent_Id());
            System.out.println("Name: " + student.getName());
            System.out.println("Course: " + student.getCourse());
            System.out.println("Marks: " + student.getMarks());

        } else {
            System.out.println("Student not found");
        }
    }

    // Display Unique Courses Using HashSet
    public void displayUniqueCourses() {

        HashSet<String> courses = new HashSet<>();

        for (Student s : s1) {
            courses.add(s.getCourse());
        }

        System.out.println("Unique Courses:");

        for (String course : courses) {
            System.out.println(course);
        }
    }

    // Find Topper
    public void findTopper() {

        if (s1.isEmpty()) {
            System.out.println("No students available");
            return;
        }

        Student topper = s1.get(0);

        for (Student s : s1) {

            if (s.getMarks() > topper.getMarks()) {
                topper = s;
            }
        }

        System.out.println("Topper Name: " + topper.getName());
        System.out.println("Topper Marks: " + topper.getMarks());
    }

    // Calculate Average Marks
    public void calculateAverageMarks() {

        if (s1.isEmpty()) {
            System.out.println("No students available");
            return;
        }

        int total = 0;

        for (Student s : s1) {
            total = total + s.getMarks();
        }

        double average = (double) total / s1.size();

        System.out.println("Average Marks: " + average);
    }

    // HashMap and HashSet Demonstration
    public void collectionDemo() {

        students.put(101, "Monali");
        students.put(102, "Rahul");
        students.put(103, "Priya");

        System.out.println(students);
        System.out.println(students.get(102));

        students.remove(102);

        System.out.println(students);
        System.out.println(students.containsKey(101));
        System.out.println(students.containsValue("Monali"));

        names.add("Monali");
        names.add("Rahul");
        names.add("Priya");
        names.add("Monali");

        System.out.println(names);
        System.out.println(names.contains("Monali"));
        System.out.println(names.contains("Amit"));

        names.remove("Rahul");

        for (String name : names) {
            System.out.println(name);
        }

        System.out.println(names);
    }

    // Getter
    public ArrayList<Student> getStudents() {
        return s1;
    }
}
