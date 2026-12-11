package uis;

/** Учебная дисциплина. */
public class Course {
    private final String code;
    private final String name;
    private final int hours;

    public Course(String code, String name, int hours) {
        this.code = code;
        this.name = name;
        this.hours = hours;
    }

    public String getCode() { return code; }
    public String getName() { return name; }
    public int getHours() { return hours; }
}
