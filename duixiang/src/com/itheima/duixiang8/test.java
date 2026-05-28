package com.itheima.duixiang8;

public class test {
    public static void main(String[] args) {
        student s1=new student();
        s1.setName("小王");
        s1.setAge(18);
        System.out.println(s1.getName());
        System.out.println(s1.getAge());
        s1.study();
        s1.eat();
        s1.sleep();
        student s=new student("李四",18);
        System.out.println(s.getName());
        System.out.println(s.getAge());
        s.study();
        s.eat();
        s.sleep();
    }
}
