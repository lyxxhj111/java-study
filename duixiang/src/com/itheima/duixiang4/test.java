package com.itheima.duixiang4;

public class test {
    public static void main(String[] args) {
        cook c = new cook();
        c.name = "小王";
        c.age = 18;
        c.cookcount = 10;
        System.out.println(c.name);
        System.out.println(c.age);
        System.out.println(c.cookcount);
        c.cooking();
    }
}
