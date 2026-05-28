package com.itheima2;

public class student {
    private String name;
    private int age;

    public student() {
    }

    public student(int age, String name) {
        this.age = age;
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
    //    属性：姓名，年龄
//    行为：使用图形，打印图形信息，并打印周长和面积
//    要求：
//    学生使用图形的方法，既能使用长方形又能使用圆形
    public void tuxing(xingzhuang xz){
        System.out.println(name+"  "+ age);
        xz.zhouchang();
        xz.mianji();
    }
}
