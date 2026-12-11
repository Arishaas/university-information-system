package uis;

/** Учебная нагрузка преподавателя по дисциплине. */
public class Workload {
    private final Teacher teacher;
    private final Course course;
    private final int hours;
    private final int semester;

    public Workload(Teacher teacher, Course course, int hours, int semester) {
        this.teacher = teacher;
        this.course = course;
        this.hours = hours;
        this.semester = semester;
    }

    public Teacher getTeacher() { return teacher; }
    public Course getCourse() { return course; }
    public int getHours() { return hours; }
    public int getSemester() { return semester; }

    @Override
    public String toString() {
        return course.getName() + ", " + hours + " ч., семестр " + semester;
    }
}
