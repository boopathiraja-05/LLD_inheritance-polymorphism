package org.example;

import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
//        Employee employee = new Employee("John", 30, "123 Main St", 5000);
//        employee.work();
//        Developer developer = new Developer("John", 30, "123 Main St", 5000, "Java");
//        developer.code();
//        Manager manager = new Manager("John", 30, "123 Main St", 5000, "Java");
//        manager.manage();
        List<Employee> employees = new ArrayList<>();
        employees.add(new Developer("John", 30, "123 Main St", 5000, "Java"));
        employees.add(new Manager("John", 30, "123 Main St", 5000, "Java"));
        for (Employee e : employees) {
            e.work();
        }
        Employee e1 = new Developer("John", 30, "123 Main St", 5000, "Java");
        e1.work();
        Employee e2 = new Manager("John", 30, "123 Main St", 5000, "Java");
        e2.work();
    }
}
