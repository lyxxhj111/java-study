package com.itheima1;

public class Student2 implements Comparable<Student2>{
    private String name;
    private int age;

    public Student2() {
    }
    public Student2(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Student2{" + "age=" + age + ", name='" + name + '\'' + '}';
    }

    @Override
    public int compareTo(Student2 o) {
        int i=this.age-o.age;
        i = i == 0 ? i = this.name.compareTo(o.name) : i;
        return i;
    }
}
