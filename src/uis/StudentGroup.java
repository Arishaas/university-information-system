package uis;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Учебная группа. */
public class StudentGroup {
    private final String name;
    private final List<Student> students = new ArrayList<>();

    public StudentGroup(String name) { this.name = name; }

    public void addStudent(Student s) { students.add(s); }
    public boolean contains(Student s) { return students.contains(s); }
    public String getName() { return name; }
    public List<Student> getStudents() { return Collections.unmodifiableList(students); }
}
