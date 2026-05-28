package com.itheima2;

public class test {
    public static void main(String[] args){
        Student s=new Student();
        s.name="惠惠";
        s.age=20;
        s.grade="大二";
        System.out.println(s.name+","+s.age+","+s.grade);
        s.eat();
        s.study();
    }
}
