package com.itheima3;

import java.util.HashSet;

public class hashiset {
    public static void main(String[] args) {
        Student s1=new Student("张三",18);
        Student s2=new Student("lisi",19);
        Student s3=new Student("张wu",18);
        Student s4=new Student("张三",18);
        HashSet<Student> set= new HashSet<>();
        System.out.println(set.add(s1));
        System.out.println(set.add(s2));
        System.out.println(set.add(s3));
        System.out.println(set.add(s4));
        set.forEach(s-> System.out.println(s));
    }
}
