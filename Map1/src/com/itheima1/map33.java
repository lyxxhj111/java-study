package com.itheima1;

import java.util.HashMap;
import java.util.Map;

public class map33 {
    public static void main(String[] args) {
        Map<String, String> m = new HashMap<>();
        m.put("1", "张三");
        m.put("2", "张三");
        m.put("3", "王五");
        m.forEach((a,b)-> System.out.println(a+"---"+b));
    }

}
