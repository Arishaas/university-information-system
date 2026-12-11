package uis;

/** Студент. */
public class Student {
    private final int id;
    private final String fullName;

    public Student(int id, String fullName) {
        this.id = id;
        this.fullName = fullName;
    }

    public int getId() { return id; }
    public String getFullName() { return fullName; }
}
