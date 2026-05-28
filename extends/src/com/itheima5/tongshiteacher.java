package com.itheima5;

public class tongshiteacher extends teacher{
    public tongshiteacher() {
    }

    public tongshiteacher(String name, int age, String subject) {
        super(name, age, subject);
    }

    public void teach(){
        System.out.println("教通识课");
    }
}
