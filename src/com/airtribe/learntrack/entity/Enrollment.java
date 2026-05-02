package com.airtribe.learntrack.entity;

/**
 * Represents a student's enrollment in a course.
 * Demonstrates: encapsulation, use of enum for status.
 */
public class Enrollment {

    private int              id;
    private int              studentId;
    private int              courseId;
    private String           enrollmentDate;
    private EnrollmentStatus status;

    // Default constructor
    public Enrollment() {}

    // Parameterized constructor – status defaults to ACTIVE
    public Enrollment(int id, int studentId, int courseId, String enrollmentDate) {
        this.id             = id;
        this.studentId      = studentId;
        this.courseId       = courseId;
        this.enrollmentDate = enrollmentDate;
        this.status         = EnrollmentStatus.ACTIVE;
    }


    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getStudentId() { return studentId; }
    public void setStudentId(int studentId) { this.studentId = studentId; }

    public int getCourseId() { return courseId; }
    public void   setCourseId(int courseId) { this.courseId = courseId; }

    public String getEnrollmentDate() { return enrollmentDate; }
    public void setEnrollmentDate(String enrollmentDate) { this.enrollmentDate = enrollmentDate; }

    public EnrollmentStatus getStatus() { return status; }
    public void setStatus(EnrollmentStatus status) { this.status = status; }

    @Override
    public String toString() {
        return "EnrollmentID=" + id
             + " | StudentID=" + studentId
             + " | CourseID="  + courseId
             + " | Date="      + enrollmentDate
             + " | Status="    + status;
    }
}
