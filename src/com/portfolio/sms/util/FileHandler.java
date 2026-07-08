package com.portfolio.sms.util;

import com.portfolio.sms.model.Student;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

/**
 * Handles persistence of Student records to and from a plain-text CSV file.
 * Demonstrates core Java File Handling (java.io) with try-with-resources.
 */
public class FileHandler {

    private final String filePath;

    public FileHandler(String filePath) {
        this.filePath = filePath;
    }

    /**
     * Writes all students to disk, overwriting any existing file.
     */
    public void saveToFile(List<Student> students) throws IOException {
        Path path = Paths.get(filePath);
        if (path.getParent() != null) {
            Files.createDirectories(path.getParent());
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            writer.write("id,name,age,department,marks");
            writer.newLine();
            for (Student s : students) {
                writer.write(s.toCSV());
                writer.newLine();
            }
        }
    }

    /**
     * Reads students back from disk. Returns an empty list if the file
     * does not exist yet (first run of the program).
     */
    public List<Student> loadFromFile() throws IOException {
        List<Student> students = new ArrayList<>();
        Path path = Paths.get(filePath);

        if (!Files.exists(path)) {
            return students;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line = reader.readLine(); // skip header
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    students.add(Student.fromCSV(line));
                }
            }
        }
        return students;
    }
}
