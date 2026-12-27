
package util;

import java.util.ArrayList;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import model.Student;

public class FileHandler {

    private final String fileName = "students.txt";

    // 1. File class: Check whether file exists
    public void checkFile() {
        File file = new File(fileName);

        if (file.exists()) {
            System.out.println("File exists.");
        } else {
            System.out.println("File does not exist.");
        }
    }

    // 2. Write using FileWriter
    public void writeFile() throws IOException {
        try (FileWriter fw = new FileWriter(fileName)) {
            fw.write("101, Monali, Java, 85");
        }

        System.out.println("Data saved successfully");
    }

    // 3. Read using FileReader
    public void readFile() throws IOException {
        try (FileReader fr = new FileReader(fileName)) {
            int ch;

            while ((ch = fr.read()) != -1) {
                System.out.print((char) ch);
            }
        }
    }

    // 4. Write using BufferedWriter
    public void writeUsingBuffer() throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(fileName))) {
            bw.write("102, Rahul, Python, 90");
            bw.newLine();
            bw.write("103, Priya, Java, 95");
        }

        System.out.println("Data saved using BufferedWriter");
    }

    // 5. Read using BufferedReader
    public void readUsingBuffer() throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;

            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        }
    }

    // 6. Write using try-with-resources
    public void writeUsingTryWithResources() throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(fileName))) {
            bw.write("104, Amit, C++, 88");
        }

        System.out.println("Data saved successfully");
    }

    // 7. Save all students
    public void saveStudents(ArrayList<Student> students) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(fileName))) {

            for (Student s : students) {
                bw.write(
                    s.getStudent_Id() + "," +
                    s.getName() + "," +
                    s.getEmail() + "," +
                    s.getMobileno() + "," +
                    s.getCourse() + "," +
                    s.getMarks() + "," +
                    s.getAddress()
                );

                bw.newLine();
            }
        }

        System.out.println("Students saved successfully");
    }

    // 8. Load all students
    public void loadStudents(ArrayList<Student> students) throws IOException {

        File file = new File(fileName);

        if (!file.exists()) {
            System.out.println("Students file not found.");
            return;
        }

        if (file.length() == 0) {
            System.out.println("Students file is empty.");
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;

            while ((line = br.readLine()) != null) {

                if (line.trim().isEmpty()) {
                    continue;
                }

                try {
                    String[] data = line.split(",", -1);

                    if (data.length != 7) {
                        throw new IllegalArgumentException();
                    }

                    int id = Integer.parseInt(data[0].trim());
                    String name = data[1].trim();
                    String email = data[2].trim();
                    String mobile = data[3].trim();
                    String course = data[4].trim();
                    int marks = Integer.parseInt(data[5].trim());
                    String address = data[6].trim();

                    Student s = new Student(
                        id, course, marks,
                        name, email, mobile, address
                    );

                    students.add(s);

                } catch (RuntimeException e) {
                    throw new IOException("Invalid student record in file: " + line);
                }
            }
        }

        System.out.println("Students loaded successfully");
    }

    // 9. Update student record directly in file
    public void updateStudentInFile(int studentId, Student updatedStudent)
            throws IOException {

        ArrayList<Student> students = new ArrayList<>();
        loadStudents(students);

        boolean found = false;

        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getStudent_Id() == studentId) {
                students.set(i, updatedStudent);
                found = true;
                break;
            }
        }

        if (found) {
            saveStudents(students);
            System.out.println("Student record updated in file.");
        } else {
            System.out.println("Student ID not found in file.");
        }
    }

    // 10. Delete student record directly from file
    public void deleteStudentFromFile(int studentId) throws IOException {

        ArrayList<Student> students = new ArrayList<>();
        loadStudents(students);

        boolean removed = false;

        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getStudent_Id() == studentId) {
                students.remove(i);
                removed = true;
                break;
            }
        }

        if (removed) {
            saveStudents(students);
            System.out.println("Student record deleted from file.");
        } else {
            System.out.println("Student ID not found in file.");
        }
    }
}
