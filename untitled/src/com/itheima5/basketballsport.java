package com.itheima5;

public class basketballsport extends  sport{
    public basketballsport() {
    }

    public basketballsport(int age, String name) {
        super(age, name);
    }

    @Override
    public void move() {
        System.out.println("篮球运动员在打篮球");
    }

}
