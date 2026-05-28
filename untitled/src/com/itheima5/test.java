package com.itheima5;

public class test {
    public static void main(String[] args) {
        person p=new pingpangteach(18,"张三");
        System.out.println(p.getAge()+p.getName());
        ((pingpangteach)p).teach();
    }
}
