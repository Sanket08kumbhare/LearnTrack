package com.airtribe.learntrack.entity;

import com.airtribe.learntrack.enums.CourseStatus;

public class Course {

    private int          id;
    private String       courseName;
    private String       description;
    private int          durationInWeeks;
    private CourseStatus status;         

    public Course() {
        this.status = CourseStatus.ACTIVE;
    }

    public Course(int id, String courseName, String description, int durationInWeeks) {
        this.id              = id;
        this.courseName      = courseName;
        this.description     = description;
        this.durationInWeeks = durationInWeeks;
        this.status          = CourseStatus.ACTIVE;
    }

    public boolean isActive() {
        return status == CourseStatus.ACTIVE;
    }

    public void activate()   { this.status = CourseStatus.ACTIVE; }
    public void deactivate() { this.status = CourseStatus.INACTIVE; }

    public String toFormattedString() {
        return String.format(
            "  ID          : %d%n" +
            "  Course Name : %s%n" +
            "  Description : %s%n" +
            "  Duration    : %d weeks%n" +
            "  Status      : %s",
            id, courseName, description, durationInWeeks, status
        );
    }


    public int getId()                          { return id; }
    public void setId(int id)                   { this.id = id; }

    public String getCourseName()               { return courseName; }
    public void setCourseName(String name)      { this.courseName = name; }

    public String getDescription()              { return description; }
    public void setDescription(String desc)     { this.description = desc; }

    public int getDurationInWeeks()             { return durationInWeeks; }
    public void setDurationInWeeks(int weeks)   { this.durationInWeeks = weeks; }

    public CourseStatus getStatus()             { return status; }
    public void setStatus(CourseStatus status)  { this.status = status; }

    @Override
    public String toString() {
        return "Course{id=" + id
                + ", name='" + courseName + "'"
                + ", duration=" + durationInWeeks + "w"
                + ", status=" + status + "}";
    }
}
