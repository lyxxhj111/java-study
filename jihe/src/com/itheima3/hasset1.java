package com.itheima3;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class hasset1 {
    public static void main(String[] args) {
        Set<String> set=new HashSet<>();
        set.add("hello");
        set.add("world");
        set.add("java");
        Iterator<String> it=set.iterator();
        while(it.hasNext()){
            System.out.println(it.next());
        }
        for (String s:set){
            System.out.println(s);
        }
        set.forEach(s-> System.out.println(s));
    }
}
