package com.airtribe.learntrack.entity;


public class Trainer extends Person {

    private String specialization;
    private boolean available;

    public Trainer() {
        super();
        this.available = true;
    }

    public Trainer(int id, String firstName, String lastName,
                   String email, String specialization) {
        super(id, firstName, lastName, email);
        this.specialization = specialization;
        this.available      = true;
    }

    @Override
    public String getDisplayName() {
        return "[Trainer] " + super.getDisplayName()
                + " (" + specialization + ")";
    }


    public String getSpecialization()               { return specialization; }
    public void setSpecialization(String spec)      { this.specialization = spec; }

    public boolean isAvailable()                    { return available; }
    public void setAvailable(boolean available)     { this.available = available; }

    @Override
    public String toString() {
        return "Trainer{id=" + getId()
                + ", name='" + getDisplayName() + "'"
                + ", specialization='" + specialization + "'"
                + ", available=" + available + "}";
    }
}
