package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;

import java.util.ArrayList;
import java.util.List;
public class StudentService {

    private final List<Student> students = new ArrayList<>();


    /** Add a student without email. */
    public Student addStudent(String firstName, String lastName, String batch) {
        validateNames(firstName, lastName);
        InputValidator.requireNonBlank(batch, "Batch");

        int id = IdGenerator.getNextStudentId();
        Student student = new Student(id, firstName.trim(), lastName.trim(), batch.trim());
        students.add(student);
        return student;
    }

    /** Add a student with email (overloaded version). */
    public Student addStudent(String firstName, String lastName, String email, String batch) {
        validateNames(firstName, lastName);
        InputValidator.requireNonBlank(batch, "Batch");
        InputValidator.requireNonBlank(email, "Email");

        int id = IdGenerator.getNextStudentId();
        Student student = new Student(id, firstName.trim(), lastName.trim(), email.trim(), batch.trim());
        students.add(student);
        return student;
    }

    /** Find a student by ID. Throws EntityNotFoundException if not found. */
    public Student findStudentById(int id) {
        for (Student s : students) {
            if (s.getId() == id) {
                return s;
            }
        }
        throw new EntityNotFoundException("Student with ID " + id + " not found.");
    }

    /** Return all students (active and inactive). */
    public List<Student> listAllStudents() {
        return new ArrayList<>(students);   // return a copy – defensive programming
    }

    /** Return only active students. */
    public List<Student> listActiveStudents() {
        List<Student> active = new ArrayList<>();
        for (Student s : students) {
            if (s.isActive()) {
                active.add(s);
            }
        }
        return active;
    }

    /**
     * Soft-delete: sets the student's active flag to false.
     * We never hard-delete so enrollments still reference valid IDs.
     */
    public void deactivateStudent(int id) {
        Student student = findStudentById(id);
        student.setActive(false);
    }

    /** Update first/last name. Batch update is a separate overload. */
    public void updateStudent(int id, String firstName, String lastName) {
        validateNames(firstName, lastName);
        Student student = findStudentById(id);
        student.setFirstName(firstName.trim());
        student.setLastName(lastName.trim());
    }

    /** Update student name AND batch (overloaded). */
    public void updateStudent(int id, String firstName, String lastName, String batch) {
        updateStudent(id, firstName, lastName);
        InputValidator.requireNonBlank(batch, "Batch");
        findStudentById(id).setBatch(batch.trim());
    }


    private void validateNames(String firstName, String lastName) {
        InputValidator.requireNonBlank(firstName, "First name");
        InputValidator.requireNonBlank(lastName,  "Last name");
    }
}
