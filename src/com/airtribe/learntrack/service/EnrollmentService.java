package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.EnrollmentStatus;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.util.IdGenerator;

import java.util.ArrayList;
import java.util.List;
public class EnrollmentService {

    private final List<Enrollment>  enrollments    = new ArrayList<>();
    private final StudentService    studentService;
    private final CourseService     courseService;

    public EnrollmentService(StudentService studentService, CourseService courseService) {
        this.studentService = studentService;
        this.courseService  = courseService;
    }


    public Enrollment enroll(int studentId, int courseId, String date) {
        // Will throw EntityNotFoundException if not found
        var student = studentService.findStudentById(studentId);
        var course  = courseService.findCourseById(courseId);

        if (!student.isActive()) {
            throw new InvalidInputException("Student ID " + studentId + " is inactive and cannot be enrolled.");
        }
        if (!course.isActive()) {
            throw new InvalidInputException("Course ID " + courseId + " is inactive. Cannot enroll students.");
        }

        // Check for duplicate active enrollment
        for (Enrollment e : enrollments) {
            if (e.getStudentId() == studentId
                    && e.getCourseId() == courseId
                    && e.getStatus() == EnrollmentStatus.ACTIVE) {
                throw new InvalidInputException(
                    "Student ID " + studentId + " is already actively enrolled in Course ID " + courseId + ".");
            }
        }

        int id = IdGenerator.getNextEnrollmentId();
        Enrollment enrollment = new Enrollment(id, studentId, courseId, date);
        enrollments.add(enrollment);
        return enrollment;
    }

    /** Return all enrollments for a given student. */
    public List<Enrollment> getEnrollmentsByStudent(int studentId) {
        studentService.findStudentById(studentId);  // validates student exists
        List<Enrollment> result = new ArrayList<>();
        for (Enrollment e : enrollments) {
            if (e.getStudentId() == studentId) result.add(e);
        }
        return result;
    }

    /** Return all enrollments for a given course. */
    public List<Enrollment> getEnrollmentsByCourse(int courseId) {
        courseService.findCourseById(courseId);     // validates course exists
        List<Enrollment> result = new ArrayList<>();
        for (Enrollment e : enrollments) {
            if (e.getCourseId() == courseId) result.add(e);
        }
        return result;
    }

    /** Find a single enrollment by its ID. */
    public Enrollment findEnrollmentById(int id) {
        for (Enrollment e : enrollments) {
            if (e.getId() == id) return e;
        }
        throw new EntityNotFoundException("Enrollment with ID " + id + " not found.");
    }

    /** Mark an enrollment as COMPLETED. */
    public void completeEnrollment(int enrollmentId) {
        Enrollment e = findEnrollmentById(enrollmentId);
        if (e.getStatus() != EnrollmentStatus.ACTIVE) {
            throw new InvalidInputException("Only ACTIVE enrollments can be marked as COMPLETED.");
        }
        e.setStatus(EnrollmentStatus.COMPLETED);
    }

    /** Mark an enrollment as CANCELLED. */
    public void cancelEnrollment(int enrollmentId) {
        Enrollment e = findEnrollmentById(enrollmentId);
        if (e.getStatus() != EnrollmentStatus.ACTIVE) {
            throw new InvalidInputException("Only ACTIVE enrollments can be cancelled.");
        }
        e.setStatus(EnrollmentStatus.CANCELLED);
    }

    /** Return all enrollments. */
    public List<Enrollment> listAllEnrollments() {
        return new ArrayList<>(enrollments);
    }
}
