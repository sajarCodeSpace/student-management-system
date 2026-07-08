package com.portfolio.sms.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Represents a single student record.
 *
 * Demonstrates encapsulation: all fields are private and accessed only
 * through getters/setters or well-defined behaviour methods.
 */
public class Student {

    private int id;
    private String name;
    private int age;
    private String department;
    private List<Integer> marks;

    public Student(int id, String name, int age, String department) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.department = department;
        this.marks = new ArrayList<>();
    }

    // ---------- Getters & Setters ----------

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public List<Integer> getMarks() {
        return Collections.unmodifiableList(marks);
    }

    public void setMarks(List<Integer> marks) {
        this.marks = new ArrayList<>(marks);
    }

    public void addMark(int mark) {
        this.marks.add(mark);
    }

    // ---------- Derived behaviour ----------

    public double getAverage() {
        if (marks.isEmpty()) {
            return 0.0;
        }
        int sum = 0;
        for (int m : marks) {
            sum += m;
        }
        return sum / (double) marks.size();
    }

    public String getGrade() {
        double avg = getAverage();
        if (avg >= 90)
            return "A";
        if (avg >= 75)
            return "B";
        if (avg >= 60)
            return "C";
        if (avg >= 40)
            return "D";
        return "F";
    }

    /**
     * Serializes this student to a single CSV line.
     * Marks are packed into a semicolon-separated sub-field.
     */
    public String toCSV() {
        StringBuilder marksField = new StringBuilder();
        for (int i = 0; i < marks.size(); i++) {
            marksField.append(marks.get(i));
            if (i < marks.size() - 1) {
                marksField.append(";");
            }
        }
        return id + "," + name + "," + age + "," + department + "," + marksField;
    }

    /**
     * Rebuilds a Student from a CSV line produced by {@link #toCSV()}.
     */
    public static Student fromCSV(String line) {
        String[] parts = line.split(",", -1);
        int id = Integer.parseInt(parts[0]);
        String name = parts[1];
        int age = Integer.parseInt(parts[2]);
        String department = parts[3];
        Student student = new Student(id, name, age, department);

        if (parts.length > 4 && !parts[4].isEmpty()) {
            String[] markTokens = parts[4].split(";");
            for (String token : markTokens) {
                student.addMark(Integer.parseInt(token));
            }
        }
        return student;
    }

    @Override
    public String toString() {
        return String.format("ID: %-4d Name: %-15s Age: %-3d Dept: %-12s  Avg: %-6.2f Grade: %s",
                id, name, age, department, getAverage(), getGrade());
    }
}
