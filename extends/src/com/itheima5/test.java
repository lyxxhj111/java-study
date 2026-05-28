package com.itheima5;

public class test {
    public static void main(String[] args) {
        yanjiusheng a1=new yanjiusheng("小王",18,"大二");
        System.out.println(a1.getName()+" "+a1.getAge()+" "+a1.getNianji());
        a1.sleep();
        a1.eat();
        a1.study();
    }
}
