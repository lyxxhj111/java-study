package com.itheima3;

import java.util.Comparator;
import java.util.Iterator;
import java.util.TreeSet;

public class TreeSet1 {
    public static void main(String[] args) {
//        Student s1=new Student("adafa",18);
//        Student s2=new Student("lisi",19);
//        Student s3=new Student("dfwu",18);
//        Student s4=new Student("sadfs",18);
//        TreeSet<Student> ts=new TreeSet();
//        System.out.println(ts.add(s1));
//        System.out.println(ts.add(s2));
//        System.out.println(ts.add(s3));
//        System.out.println(ts.add(s4));
//        ts.forEach(s-> System.out.println(s));

        TreeSet<String> ts1=new TreeSet<>((o1,o2)-> {
                int i = o1.length() - o2.length();
                i = i == 0 ? o1.compareTo(o2) : i;
                return i;
        });
        ts1.add("hello");
        ts1.add("world");
        ts1.add("java");
        ts1.add("abcd");
        for (String s : ts1) {
            System.out.println(s);
        }

//        TreeSet<Integer> ts=new TreeSet();
//        ts.add(10);
//        ts.add(5);
//        ts.add(20);
//        ts.add(15);
//        System.out.println(ts);
//        Iterator<Integer> i = ts.iterator();
//        while(i.hasNext()){
//            System.out.println(i.next());
//        }
//        for (Integer i1:ts) {
//            System.out.println(i1);
//        }
//        ts.forEach(i1-> System.out.println(i1));
    }
}
