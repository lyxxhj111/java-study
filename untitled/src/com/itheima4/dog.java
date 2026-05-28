package com.itheima4;

public class dog extends animal implements swim{
    public dog() {
    }

    public dog(String name, String color) {
        super(name, color);
    }

    @Override
    public void eat() {
        System.out.println("狗吃骨头");
    }

    @Override
    public void swim() {
        System.out.println("狗会游");
    }
}
