package com.itheima4;

public class student extends person{
    String grade="大二";
    public student(){
        System.out.println("子类空惨");

    }
    public student(String name,int age,String grade){
        super(name,age);
        this.grade=grade;
        System.out.println("子类带参");
    }
}
