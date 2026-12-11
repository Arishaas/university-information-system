package uis;

/** Сотрудник деканата. */
public class DeanOfficeStaff extends Employee {
    public DeanOfficeStaff(int id, String fullName, String email, String password) {
        super(id, fullName, email, password);
    }

    /** UC: Сформировать отчёт по нагрузке. */
    public Report generateWorkloadReport(Department department) {
        Report r = new Report("Отчёт по нагрузке, кафедра: " + department.getName());
        for (Teacher t : department.getTeachers()) {
            r.addLine(t.getFullName() + " — " + t.getTotalHours() + " ч.");
        }
        return r;
    }

    /** UC: Сформировать отчёт по публикациям. */
    public Report generatePublicationReport(Department department) {
        Report r = new Report("Отчёт по публикациям, кафедра: " + department.getName());
        for (Teacher t : department.getTeachers()) {
            r.addLine(t.getFullName() + " — публикаций: " + t.getPublications().size());
        }
        return r;
    }
}
