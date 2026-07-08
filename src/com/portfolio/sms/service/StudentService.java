package com.portfolio.sms.service;

import com.portfolio.sms.exception.InvalidMarksException;
import com.portfolio.sms.exception.StudentNotFoundException;
import com.portfolio.sms.model.Student;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Core business logic for managing students in memory.
 * Backed by a LinkedHashMap (Collections framework) keyed by student ID,
 * which preserves insertion order while giving O(1) lookup.
 */
public class StudentService {

    private final Map<Integer, Student> students = new LinkedHashMap<>();

    public Student addStudent(int id, String name, int age, String department) {
        Student student = new Student(id, name, age, department);
        students.put(id, student);
        return student;
    }

    public void loadAll(List<Student> loaded) {
        students.clear();
        for (Student s : loaded) {
            students.put(s.getId(), s);
        }
    }

    public Student getStudent(int id) throws StudentNotFoundException {
        Student student = students.get(id);
        if (student == null) {
            throw new StudentNotFoundException("No student found with ID " + id);
        }
        return student;
    }

    public void updateStudent(int id, String name, int age, String department)
            throws StudentNotFoundException {
        Student student = getStudent(id);
        student.setName(name);
        student.setAge(age);
        student.setDepartment(department);
    }

    public void deleteStudent(int id) throws StudentNotFoundException {
        if (!students.containsKey(id)) {
            throw new StudentNotFoundException("No student found with ID " + id);
        }
        students.remove(id);
    }

    public void addMark(int id, int mark) throws StudentNotFoundException, InvalidMarksException {
        if (mark < 0 || mark > 100) {
            throw new InvalidMarksException("Mark must be between 0 and 100, got: " + mark);
        }
        Student student = getStudent(id);
        student.addMark(mark);
    }

    public List<Student> getAllStudents() {
        return new ArrayList<>(students.values());
    }

    public List<Student> searchByName(String keyword) {
        List<Student> results = new ArrayList<>();
        String lowerKeyword = keyword.toLowerCase();
        for (Student s : students.values()) {
            if (s.getName().toLowerCase().contains(lowerKeyword)) {
                results.add(s);
            }
        }
        return results;
    }

    public List<Student> getSortedByAverage(boolean descending) {
        List<Student> sorted = new ArrayList<>(students.values());
        Comparator<Student> byAverage = Comparator.comparingDouble(Student::getAverage);
        sorted.sort(descending ? byAverage.reversed() : byAverage);
        return sorted;
    }

    public double getClassAverage() {
        if (students.isEmpty()) {
            return 0.0;
        }
        double total = 0;
        for (Student s : students.values()) {
            total += s.getAverage();
        }
        return total / students.size();
    }

    public int getTotalStudents() {
        return students.size();
    }

    public boolean exists(int id) {
        return students.containsKey(id);
    }
}
