package com.airtribe.learntrack.util;

/**
 * Centralized ID generator using static counters.
 * Demonstrates: static fields, static methods, utility class pattern.
 *
 * Why static?
 *   ID counters must be shared across ALL instances of a service —
 *   making them static ensures a single source of truth for each counter.
 */
public class IdGenerator {

    // Static counters – one per entity type
    private static int studentCounter    = 0;
    private static int courseCounter     = 0;
    private static int enrollmentCounter = 0;
    private static int trainerCounter    = 0;

    // Private constructor – this class should never be instantiated
    private IdGenerator() {}

    public static int getNextStudentId()    { return ++studentCounter; }
    public static int getNextCourseId()     { return ++courseCounter; }
    public static int getNextEnrollmentId() { return ++enrollmentCounter; }
    public static int getNextTrainerId()    { return ++trainerCounter; }

    /** Resets all counters – useful for testing. */
    public static void resetAll() {
        studentCounter    = 0;
        courseCounter     = 0;
        enrollmentCounter = 0;
        trainerCounter    = 0;
    }
}
