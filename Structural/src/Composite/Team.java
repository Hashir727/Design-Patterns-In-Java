package Composite;

import java.util.ArrayList;
import java.util.List;

public class Team implements Employee {
    private List<Employee> employees = new ArrayList<>();

    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    public void removeEmployee(Employee employee) {
        employees.remove(employee);
    }

    @Override
    public void showDetails() {
//        employees.forEach(Employee::showDetails);
        for (Employee employee : employees) {
            employee.showDetails();
        }
    }
}
