package org.example;

public class Manager extends Employee {
    String department;

    public Manager(String name, int age, String address, int salary, String department) {
        super(name, age, address, salary);
        this.department = department;
    }

    public void manage() {
        System.out.println("Manager is managing");
    }

    public void work() {
        System.out.println("Manager is working");
    }
}
