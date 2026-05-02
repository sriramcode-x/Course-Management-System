package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;

import java.util.ArrayList;
import java.util.List;

/**
 * Manages all Course operations.
 */
public class CourseService {

    private final List<Course> courses = new ArrayList<>();

    /** Add a new course. */
    public Course addCourse(String courseName, String description, int durationInWeeks) {
        InputValidator.requireNonBlank(courseName, "Course name");
        InputValidator.requireNonBlank(description, "Description");
        InputValidator.requirePositive(durationInWeeks, "Duration in weeks");

        int id = IdGenerator.getNextCourseId();
        Course course = new Course(id, courseName.trim(), description.trim(), durationInWeeks);
        courses.add(course);
        return course;
    }

    /** Find a course by ID. Throws EntityNotFoundException if missing. */
    public Course findCourseById(int id) {
        for (Course c : courses) {
            if (c.getId() == id) {
                return c;
            }
        }
        throw new EntityNotFoundException("Course with ID " + id + " not found.");
    }

    /** Return all courses. */
    public List<Course> listAllCourses() {
        return new ArrayList<>(courses);
    }

    /** Return only active courses. */
    public List<Course> listActiveCourses() {
        List<Course> active = new ArrayList<>();
        for (Course c : courses) {
            if (c.isActive()) active.add(c);
        }
        return active;
    }

    /** Toggle a course's active status. */
    public void toggleCourseStatus(int id) {
        Course course = findCourseById(id);
        course.setActive(!course.isActive());
    }

    /** Update course name and description. */
    public void updateCourse(int id, String courseName, String description) {
        InputValidator.requireNonBlank(courseName,  "Course name");
        InputValidator.requireNonBlank(description, "Description");
        Course course = findCourseById(id);
        course.setCourseName(courseName.trim());
        course.setDescription(description.trim());
    }
}
