package uis;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Преподаватель научно-педагогического состава. */
public class Teacher extends Employee {
    private String position;
    private String degree;
    private final List<Workload> workloads = new ArrayList<>();
    private final List<Publication> publications = new ArrayList<>();

    public Teacher(int id, String fullName, String email, String password,
                   String position, String degree) {
        super(id, fullName, email, password);
        this.position = position;
        this.degree = degree;
    }

    /** UC: Выставить оценки. */
    public void enterGrade(Gradebook gradebook, Student student, int value) {
        gradebook.addGrade(student, value);
    }

    /** UC: Сформировать ведомость. */
    public void submitGradebook(Gradebook gradebook) {
        gradebook.submit();
    }

    /** UC: Просмотреть нагрузку. */
    public List<Workload> viewWorkload() {
        return Collections.unmodifiableList(workloads);
    }

    /** UC: Зарегистрировать публикацию. */
    public Publication registerPublication(String title, int year, String journal) {
        Publication p = new Publication(title, year, journal, this);
        publications.add(p);
        return p;
    }

    public void addWorkload(Workload w) { workloads.add(w); }

    public int getTotalHours() {
        int sum = 0;
        for (Workload w : workloads) sum += w.getHours();
        return sum;
    }

    public List<Publication> getPublications() { return Collections.unmodifiableList(publications); }
    public String getPosition() { return position; }
    public String getDegree() { return degree; }
}
