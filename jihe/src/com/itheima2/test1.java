package com.itheima2;

import java.util.ArrayList;

public class test1 {
    public static void main(String[] args) {
        ArrayList<lihuacat> list1=new ArrayList<>();
        ArrayList<bosecat> list2=new ArrayList<>();
        ArrayList<hashidog> list3=new ArrayList<>();
        ArrayList<taididog> list4=new ArrayList<>();
        lihuacat lh=new lihuacat();
        lh.setAge(10);
        lh.setName("lh");
        list1.add(lh);
        keepPet(list1);
        keepPet(list2);
//        keepPet(list3);
//        keepPet(list4);
    }
    public static void keepPet(ArrayList<? extends cat> list){
        for (cat c : list) {
            System.out.println(c.getAge()+c.getName());
            c.eat();
        }
    }
}
