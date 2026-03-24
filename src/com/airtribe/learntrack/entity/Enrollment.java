package com.airtribe.learntrack.entity;

import com.airtribe.learntrack.enums.EnrollmentStatus;
import java.time.LocalDate;

/**
 * Represents a student's enrollment in a specific course.
 *
 * Demonstrates:
 *   - Encapsulation
 *   - Enum usage (EnrollmentStatus)
 *   - java.time.LocalDate for dates (no legacy Date class)
 */
public class Enrollment {

    // ── Fields ────────────────────────────────────────────
    private int              id;
    private int              studentId;
    private int              courseId;
    private LocalDate        enrollmentDate;
    private EnrollmentStatus status;

    // ── Constructors ──────────────────────────────────────

    /** Default constructor. */
    public Enrollment() {
        this.status         = EnrollmentStatus.ACTIVE;
        this.enrollmentDate = LocalDate.now();
    }

    /** Full parameterized constructor. */
    public Enrollment(int id, int studentId, int courseId) {
        this.id             = id;
        this.studentId      = studentId;
        this.courseId       = courseId;
        this.enrollmentDate = LocalDate.now();
        this.status         = EnrollmentStatus.ACTIVE;
    }

    // ── Business helpers ──────────────────────────────────

    public boolean isActive()    { return status == EnrollmentStatus.ACTIVE; }
    public void markCompleted()  { this.status = EnrollmentStatus.COMPLETED; }
    public void markCancelled()  { this.status = EnrollmentStatus.CANCELLED; }

    // ── Display helper ────────────────────────────────────

    public String toFormattedString() {
        return String.format(
            "  Enrollment ID : %d%n" +
            "  Student ID    : %d%n" +
            "  Course ID     : %d%n" +
            "  Enrolled On   : %s%n" +
            "  Status        : %s",
            id, studentId, courseId, enrollmentDate, status
        );
    }

    // ── Getters & Setters ─────────────────────────────────

    public int getId()                                  { return id; }
    public void setId(int id)                           { this.id = id; }

    public int getStudentId()                           { return studentId; }
    public void setStudentId(int studentId)             { this.studentId = studentId; }

    public int getCourseId()                            { return courseId; }
    public void setCourseId(int courseId)               { this.courseId = courseId; }

    public LocalDate getEnrollmentDate()                { return enrollmentDate; }
    public void setEnrollmentDate(LocalDate date)       { this.enrollmentDate = date; }

    public EnrollmentStatus getStatus()                 { return status; }
    public void setStatus(EnrollmentStatus status)      { this.status = status; }

    @Override
    public String toString() {
        return "Enrollment{id=" + id
                + ", studentId=" + studentId
                + ", courseId=" + courseId
                + ", date=" + enrollmentDate
                + ", status=" + status + "}";
    }
}
