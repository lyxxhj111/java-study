package com.itheima3;

import java.util.TreeSet;

public class treeset {
    public static void main(String[] args) {
        Student2 s1 = new Student2("zhangsan",45,12,42,49);
        Student2 s2 = new Student2("lisi",44,16,32,43);
        Student2 s3 = new Student2("wangwu",46,14,62,41);
        Student2 s4 = new Student2("zhaoliu",35,84,62,45);
        TreeSet<Student2> ts = new TreeSet<>();
        ts.add(s1);
        ts.add(s2);
        ts.add(s3);
        ts.add(s4);
        ts.forEach(s-> System.out.println(s));
    }
}
