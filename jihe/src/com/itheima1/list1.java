package com.itheima1;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

public class list1 {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        list.add("hello");
        list.add("world");
        list.add("java");
        list.remove(1);
        System.out.println(list);
        list.set(1,"java1");
        System.out.println(list);
        ListIterator<String> iterator = list.listIterator();
        while(iterator.hasNext()){
            String next=iterator.next();
            System.out.println(next);
        }
    }
}
