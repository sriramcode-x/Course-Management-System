package com.airtribe.learntrack.entity;

public class Student extends Person {

    private String  batch;
    private boolean active;

    // Constructor overload 1 – without email
    public Student(int id, String firstName, String lastName, String batch) {
        super(id, firstName, lastName, "N/A");
        this.batch  = batch;
        this.active = true;
    }

    // Constructor overload 2 – with email
    public Student(int id, String firstName, String lastName, String email, String batch) {
        super(id, firstName, lastName, email);
        this.batch  = batch;
        this.active = true;
    }

   // method overriding from super class
    @Override
    public String getDisplayName() {
        return super.getDisplayName() + " [Batch: " + batch + "]";
    }

    public String  getBatch() { return batch; }
    public void  setBatch(String batch) { this.batch = batch; }

    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }

    @Override
    public String toString() {
        return super.toString() + " | Batch=" + batch + " | Active=" + active;
    }
}
