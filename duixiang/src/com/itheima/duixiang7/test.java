package com.itheima.duixiang7;

public class test {
    public static void main(String[] args) {
        //定义一个Javabean类描述学生
        //属性：姓名年龄性别身高
        newf n=new newf();
        newf n2=new newf("小王",18,"男",180);
        System.out.println(n2.getName());
        System.out.println(n2.getAge());
        System.out.println(n2.getGender());
        System.out.println(n2.getHeight());
        n2.setAge(19);
        System.out.println(n2.getAge());
    }

}
