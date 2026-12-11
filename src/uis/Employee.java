package uis;

/** Сотрудник университета (абстрактный). */
public abstract class Employee {
    private final int id;
    private String fullName;
    private String email;
    private String password;

    protected Employee(int id, String fullName, String email, String password) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.password = password;
    }

    public boolean checkPassword(String candidate) { return password.equals(candidate); }
    public int getId() { return id; }
    public String getFullName() { return fullName; }
    public String getEmail() { return email; }
}
