package com.itheima1;

import java.util.TreeMap;

public class TreeMap2 {
    public static void main(String[] args) {
        Student2 s1=new Student2("asva",23);
        Student2 s2=new Student2("lisi",23);
        Student2 s3=new Student2("adsf",21);
        TreeMap<Student2,String> tm=new TreeMap<>();
        tm.put(s1,"北京");
        tm.put(s2,"上海");
        tm.put(s3,"广州");
        tm.forEach((a,b)-> System.out.println(a.getName()+"---"+a.getAge()+"---"+b));
    }
}
