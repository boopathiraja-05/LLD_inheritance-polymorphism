package org.example;

public class Developer extends Employee {
    String techStack;

    public Developer(String name, int age, String address, int salary, String techStack) {
        super(name, age, address, salary);
        this.techStack = techStack;
    }

    public void code() {
        System.out.println("Developer is coding");
    }

    public void work() {
        System.out.println("Developer is working");
    }
}
