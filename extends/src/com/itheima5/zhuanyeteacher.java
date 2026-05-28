package com.itheima5;

public class zhuanyeteacher extends teacher{
    public zhuanyeteacher() {
    }

    public zhuanyeteacher(String name, int age, String subject) {
        super(name, age, subject);
    }

    public void teach(){
        System.out.println("教专业课");
    }
}
