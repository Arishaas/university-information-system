package uis;

import java.io.PrintStream;
import java.nio.file.Path;
import java.util.List;

/** Демонстрация работы УИС (научно-педагогический состав). */
public class Main {
    public static void main(String[] args) throws Exception {
        System.setOut(new PrintStream(System.out, true, "UTF-8"));
        System.out.println("=== Университетская информационная система ===");

        // Данные
        DepartmentHead head = new DepartmentHead(1, "Иванов И.И.", "ivanov@uni.ru", "pass1", "Профессор", "д.т.н.");
        Teacher petrov = new Teacher(2, "Петров П.П.", "petrov@uni.ru", "pass2", "Доцент", "к.т.н.");
        DeanOfficeStaff dean = new DeanOfficeStaff(3, "Сидорова А.А.", "sidorova@uni.ru", "pass3");
        Department dept = new Department("Кафедра ПИ", head);
        dept.addTeacher(petrov);

        AuthService auth = new AuthService();
        auth.register(head); auth.register(petrov); auth.register(dean);

        Course oop = new Course("CS101", "Объектно-ориентированное программирование", 120);
        Course uml = new Course("CS202", "Моделирование на UML", 80);

        // UC: Передать данные о студентах (внешняя система)
        StudentGroup group = new StudentGroup("ПИ-21");
        new AcademicOfficeGateway().receiveStudents(group, List.of(
                new Student(1, "Алексеев А."), new Student(2, "Борисова Б."), new Student(3, "Волков В.")));
        System.out.println("[Учебный отдел] Получено студентов в группе " + group.getName() + ": "
                + group.getStudents().size());

        // UC: Авторизоваться
        Employee e = auth.login("ivanov@uni.ru", "pass1");
        System.out.println("[Вход] Пользователь: " + e.getFullName());

        // UC: Распределить нагрузку
        head.assignWorkload(petrov, oop, 120, 3);
        head.assignWorkload(petrov, uml, 80, 3);
        try {
            head.assignWorkload(petrov, oop, 800, 4);
        } catch (IllegalStateException ex) {
            System.out.println("[Нагрузка] Отказ: " + ex.getMessage());
        }

        // UC: Просмотреть нагрузку
        System.out.println("[Нагрузка] " + petrov.getFullName() + ":");
        for (Workload w : petrov.viewWorkload()) System.out.println("   * " + w);
        System.out.println("   Итого: " + petrov.getTotalHours() + " ч.");

        // UC: Выставить оценки, Сформировать ведомость, Утвердить ведомость
        Gradebook gb = new Gradebook(oop, group);
        int[] marks = {5, 4, 3};
        for (int i = 0; i < marks.length; i++) {
            petrov.enterGrade(gb, group.getStudents().get(i), marks[i]);
        }
        System.out.println("[Ведомость] Статус: " + gb.getStatus());
        petrov.submitGradebook(gb);
        System.out.println("[Ведомость] Статус: " + gb.getStatus());
        head.approveGradebook(gb);
        System.out.println("[Ведомость] Статус: " + gb.getStatus());

        // UC: Зарегистрировать публикацию
        petrov.registerPublication("Подходы к UML-моделированию", 2026, "Вестник ВГУ");
        head.registerPublication("Архитектура информационных систем", 2025, "Программные продукты");

        // UC: Сформировать отчёты (+ extend: экспорт)
        Report r1 = dean.generateWorkloadReport(dept);
        Report r2 = dean.generatePublicationReport(dept);
        System.out.println();
        System.out.print(r1);
        System.out.println();
        System.out.print(r2);
        r1.exportToText(Path.of("workload-report.txt"));
        System.out.println("\n[Экспорт] Отчёт сохранён в workload-report.txt");
    }
}
