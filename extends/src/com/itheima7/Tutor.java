package com.itheima7;

public class Tutor extends teacher{
    public Tutor() {
    }

    public Tutor(String number, String name) {
        super(number, name);
    }
    @Override
    public void work() {
        System.out.println("老师" + super.getName() + "正在帮助学生学习");
    }
}
