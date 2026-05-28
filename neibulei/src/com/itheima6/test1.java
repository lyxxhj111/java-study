package com.itheima6;

import java.util.ArrayList;

public class test1 {
    public static void main(String[] args){
//        需求：定义一个集合，添加一些学生对象
//        学生类的属性为：id,姓名，年龄。
//        要求：
//        1.遍历集合，将所有学生的属性打印在控制台上，每个学生一行
//        2.定义一个方法，根据id查找学生的信息。
//        存在：返回索引
//        不存在：返回-1
        ArrayList<student> list = new ArrayList();
        student s1 = new student("001","张三",20);
        student s2 = new student("002","李四",21);
        student s3 = new student("003","王五",22);
        list.add(s1);
        list.add(s2);
        list.add(s3);
        for (int i = 0; i < list.size(); i++) {
            student s=list.get(i);
            System.out.println(s.getId()+s.getName()+s.getAge());
        }
        find("002",list);
    }
    //        2.定义一个方法，根据id查找学生的信息。
//        存在：返回索引
//        不存在：返回-1
    public static void find(String id, ArrayList<student> list){
        for (int i = 0; i < list.size(); i++) {
            student s=list.get(i);
            if(s.getId().equals(id)){
                System.out.println(s.getId()+s.getName()+s.getAge());
            }
        }
        System.out.println("-1");
    }
}
