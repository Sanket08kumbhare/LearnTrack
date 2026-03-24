package com.airtribe.learntrack.util;


public class IdGenerator {

   
    private static int studentCounter    = 0;
    private static int courseCounter     = 0;
    private static int enrollmentCounter = 0;

    private IdGenerator() {}

    public static int getNextStudentId() {
        return ++studentCounter;
    }

    public static int getNextCourseId() {
        return ++courseCounter;
    }

    public static int getNextEnrollmentId() {
        return ++enrollmentCounter;
    }

    public static int currentStudentId()    { return studentCounter; }
    public static int currentCourseId()     { return courseCounter; }
    public static int currentEnrollmentId() { return enrollmentCounter; }
}
