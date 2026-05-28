package com.itheima4;

public class person {
    String name;
    int age;
    public person(){
        this("同学",18);
        System.out.println("父类无参构造方法");

    }

    public person(String name, int age) {
        System.out.println("父类有参");
        this.name = name;
        this.age = age;
    }
}
