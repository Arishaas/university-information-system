package uis;

import java.util.ArrayList;
import java.util.List;

/** UC: Авторизоваться. */
public class AuthService {
    private final List<Employee> employees = new ArrayList<>();

    public void register(Employee e) { employees.add(e); }

    public Employee login(String email, String password) {
        for (Employee e : employees) {
            if (e.getEmail().equals(email) && e.checkPassword(password)) return e;
        }
        throw new SecurityException("Неверный email или пароль");
    }
}
