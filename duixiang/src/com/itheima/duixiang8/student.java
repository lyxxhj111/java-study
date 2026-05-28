package com.itheima.duixiang8;

public class student {
//    定义一个Javabean类描述学生：
//    属性：姓名年龄
//    行为：学习，吃饭，睡觉
    private String name;
    private int age;
//    无参构造
    public student(){
    }
//    全参数构造
    public student(String name,int age){
        this.name=name;
        this.age=age;
    }
    public void setName(String name){
        this.name=name;
    }
    public String getName(){
        return name;
    }
    public void setAge(int age){
        this.age=age;
    }
    public int getAge(){
        return age;
    }
    public void study(){
        System.out.println(name+"正在学习");
    }
    public void eat(){
        System.out.println(name+"正在吃饭");
    }
    public void sleep(){
        System.out.println(name+"正在睡觉");
    }
}
