package com.itheima1;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.function.Consumer;

public class collectionTest {
    public static void main(String[] args) {
        Collection<String> c=new ArrayList<>();
        c.add("hello");
        c.add("world");
        c.add("java");
        Iterator<String> iterator = c.iterator();
        while(iterator.hasNext()){
//            String next = ;
            System.out.println(iterator.next());
        }
//        for (String s : c) {
//            System.out.println(s);
//        }
//        for(String s:c){
//            System.out.println(s);
//        }
//        c.forEach(new Consumer< String>(){
//            public void accept(String s){
//                System.out.println(s);
//            }
//        });
//       c.forEach(s-> System.out.println(s));

    }
}
