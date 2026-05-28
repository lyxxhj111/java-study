package com.itheima4;

public class test {
    public static void main(String[] args) {
        student a=new student();
        System.out.println(a.name+" "+a.age+" "+a.grade);
        teacher b=new teacher("xiong",20,"java");
        System.out.println(b.name+" "+b.age+" "+b.subject);
    }
}
