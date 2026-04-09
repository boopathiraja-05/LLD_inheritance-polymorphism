package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        Employee employee = new Employee("John", 30, "123 Main St", 5000);
        employee.work();
        Developer developer = new Developer("John", 30, "123 Main St", 5000, "Java");
        developer.code();
        Manager manager = new Manager("John", 30, "123 Main St", 5000, "Java");
        manager.manage();
        developer.work();
        manager.work();
    }
}
