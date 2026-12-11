package uis;

import java.util.List;

/** Интерфейс к внешней системе «Учебный отдел». UC: Передать данные о студентах. */
public class AcademicOfficeGateway {
    public void receiveStudents(StudentGroup group, List<Student> students) {
        for (Student s : students) group.addStudent(s);
    }
}
