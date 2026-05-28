package com.itheima.duixiang5;

public class test {
    public static void main (String[] args){
        worker w=new worker();
        w.name="小王";
        w.age=18;
        w.workage=10;
        System.out.println(w.name);
        System.out.println(w.age);
        System.out.println(w.workage);
        w.work();
    }
}
