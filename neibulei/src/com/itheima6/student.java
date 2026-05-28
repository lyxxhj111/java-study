package com.itheima6;

public class student {
//    需求：定义一个集合，添加一些学生对象
//        学生类的属性为：id,姓名，年龄。
    private String id;
    private String name;
    private int age;
    public student(String id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }
    public student() {
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
