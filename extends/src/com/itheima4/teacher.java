package com.itheima4;

public class teacher extends person {
    String subject;

    public teacher() {
        System.out.println("子类空参");
    }

    public teacher(String name, int age, String subject) {
        super(name, age);
        this.subject = subject;
        System.out.println("子类有参");
    }
}
