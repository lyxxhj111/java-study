package com.itheima1;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class map2 {
    public static void main(String[] args) {
        Map<String, String> m = new HashMap<>();
        m.put("1", "张三");
        m.put("2", "张三");
        m.put("3", "王五");
        Set<Map.Entry<String, String>> entries = m.entrySet();
        for (Map.Entry<String, String> entry : entries) {
            System.out.println(entry.getKey()+"---"+entry.getValue());
        }
        System.out.println("-----------------");
        Iterator<Map.Entry<String, String>> s1 = entries.iterator();
        while (s1.hasNext()){
            Map.Entry<String, String> entry = s1.next();
            System.out.println(entry.getKey()+"---"+entry.getValue());
        }
        System.out.println("-----------------");
        entries.forEach(entry-> System.out.println(entry.getKey()+"---"+entry.getValue()));
    }
}
