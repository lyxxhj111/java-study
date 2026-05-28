package com.itheima1;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class HashMapTest1 {
    public static void main(String[] args) {
        HashMap<Student1, String> hs= new HashMap<>();
        hs.put(new Student1("张三",23),"北京");
        hs.put(new Student1("李四",24),"上海");
        hs.put(new Student1("王五",21),"广州");
        Set<Student1> s1 = hs.keySet();
        for (Student1 student1 : s1) {
            String value=hs.get(student1);
            System.out.println(student1+"---"+value);
        }
        System.out.println("-----------------");
        Set<Map.Entry<Student1, String>> entries = hs.entrySet();
        for (Map.Entry<Student1, String> entry : entries) {
            System.out.println(entry.getKey()+"---"+entry.getValue());
        }
        System.out.println("-----------------");
        hs.forEach((a,b)->System.out.println(a.getName()+"---"+a.getAge()+"---"+b));
    }
}
