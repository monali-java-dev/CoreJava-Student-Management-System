package service;

import java.util.Scanner;
import exception.DuplicateStudentException;
import exception.StudentNotFoundException;

public interface StudentOperations {

    void addStudent(Scanner sc) throws DuplicateStudentException;

    void viewStudents();

    void searchStudent(int studentId) throws StudentNotFoundException;

    void updateStudent(int studentId, Scanner sc);

    void deleteStudent(int studentId);
}