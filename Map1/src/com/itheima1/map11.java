package com.itheima1;

import java.sql.SQLOutput;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class map11 {
    public static void main(String[] args) {
        Map<String, String> m = new HashMap<>();
        m.put("1", "张三");
        m.put("2", "张三");
        m.put("3", "王五");
        Set<String> s1 = m.keySet();
        s1.forEach(key-> System.out.println(key+"--"+m.get(key)));
        for (String s : s1) {
            System.out.println(s+"--"+m.get(s));
        }
        System.out.println("-----------------");
        Iterator<String> s2=m.keySet().iterator();
        while(s2.hasNext()){
            String key=s2.next();
            System.out.println(key+"--"+m.get(key));
        }
    }

}
