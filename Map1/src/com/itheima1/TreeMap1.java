package com.itheima1;

import java.util.Comparator;
import java.util.TreeMap;

public class TreeMap1 {
    public static void main(String[] args) {
        TreeMap<Integer,String> tm=new TreeMap<>((o1,o2)-> o2-o1);
//        TreeMap<Integer,String> tm = new TreeMap<>((o1, o2) -> o1 - o2);

        tm.put(3,"王五");
        tm.put(1,"张三");
        tm.put(2,"张三");

        System.out.println(tm);
    }
}
