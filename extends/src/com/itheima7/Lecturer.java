package com.itheima7;

public class Lecturer extends teacher{
    public Lecturer() {
    }

    public Lecturer(String number, String name) {
        super(number, name);
    }
    @Override
    public void work(){
        System.out.println("老师正在讲课");
    }
}
