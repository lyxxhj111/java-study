package com.itheima5;

public abstract class sport extends person{
    public sport() {
    }

    public sport(int age, String name) {
        super(age, name);
    }
    public abstract void move();
}
