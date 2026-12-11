package uis;

/** Заведующий кафедрой (является преподавателем). */
public class DepartmentHead extends Teacher {
    public static final int MAX_HOURS = 900;

    public DepartmentHead(int id, String fullName, String email, String password,
                          String position, String degree) {
        super(id, fullName, email, password, position, degree);
    }

    /** UC: Распределить нагрузку. */
    public Workload assignWorkload(Teacher teacher, Course course, int hours, int semester) {
        if (teacher.getTotalHours() + hours > MAX_HOURS) {
            throw new IllegalStateException("Превышен лимит нагрузки " + MAX_HOURS + " ч. у "
                    + teacher.getFullName());
        }
        Workload w = new Workload(teacher, course, hours, semester);
        teacher.addWorkload(w);
        return w;
    }

    /** UC: Утвердить ведомость. */
    public void approveGradebook(Gradebook gradebook) {
        gradebook.approve();
    }
}
