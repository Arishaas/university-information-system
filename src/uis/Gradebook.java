package uis;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Ведомость по дисциплине и группе. */
public class Gradebook {
    private final Course course;
    private final StudentGroup group;
    private final List<Grade> grades = new ArrayList<>();
    private GradebookStatus status = GradebookStatus.DRAFT;

    public Gradebook(Course course, StudentGroup group) {
        this.course = course;
        this.group = group;
    }

    public Grade addGrade(Student student, int value) {
        if (status != GradebookStatus.DRAFT) throw new IllegalStateException("Ведомость уже закрыта для правок");
        if (!group.contains(student)) throw new IllegalArgumentException("Студент не из этой группы");
        Grade g = new Grade(student, value);
        grades.add(g);
        return g;
    }

    public void submit() {
        if (status != GradebookStatus.DRAFT) throw new IllegalStateException("Ведомость не в состоянии DRAFT");
        if (grades.size() < group.getStudents().size())
            throw new IllegalStateException("Выставлены не все оценки");
        status = GradebookStatus.FILLED;
    }

    public void approve() {
        if (status != GradebookStatus.FILLED) throw new IllegalStateException("Ведомость не в состоянии FILLED");
        status = GradebookStatus.APPROVED;
    }

    public GradebookStatus getStatus() { return status; }
    public Course getCourse() { return course; }
    public StudentGroup getGroup() { return group; }
    public List<Grade> getGrades() { return Collections.unmodifiableList(grades); }
}
