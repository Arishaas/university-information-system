package uis;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Кафедра. */
public class Department {
    private final String name;
    private DepartmentHead head;
    private final List<Teacher> teachers = new ArrayList<>();

    public Department(String name, DepartmentHead head) {
        this.name = name;
        this.head = head;
        teachers.add(head);
    }

    public void addTeacher(Teacher t) { teachers.add(t); }
    public String getName() { return name; }
    public DepartmentHead getHead() { return head; }
    public List<Teacher> getTeachers() { return Collections.unmodifiableList(teachers); }
}
