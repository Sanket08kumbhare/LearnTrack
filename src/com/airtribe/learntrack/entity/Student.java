package com.airtribe.learntrack.entity;

public class Student extends Person {

   
    private String  batch;
    private boolean active;

    public Student() {
        super();
        this.active = true;
    }

    public Student(int id, String firstName, String lastName, String batch) {
        super(id, firstName, lastName, null);
        this.batch  = batch;
        this.active = true;
    }

    public Student(int id, String firstName, String lastName,
                   String email, String batch) {
        super(id, firstName, lastName, email);
        this.batch  = batch;
        this.active = true;
    }

    @Override
    public String getDisplayName() {
        return super.getDisplayName() + " [" + batch + "]";
    }

    public String getBatch()             { return batch; }
    public void setBatch(String batch)   { this.batch = batch; }

    public boolean isActive()            { return active; }
    public void setActive(boolean active){ this.active = active; }
    
    public String toFormattedString() {
        return String.format(
            "  ID      : %d%n" +
            "  Name    : %s%n" +
            "  Email   : %s%n" +
            "  Batch   : %s%n" +
            "  Status  : %s",
            getId(),
            getDisplayName(),
            getEmail() != null ? getEmail() : "N/A",
            batch,
            active ? "Active" : "Inactive"
        );
    }

    @Override
    public String toString() {
        return "Student{id=" + getId()
                + ", name='" + getDisplayName() + "'"
                + ", email='" + getEmail() + "'"
                + ", batch='" + batch + "'"
                + ", active=" + active + "}";
    }
}
