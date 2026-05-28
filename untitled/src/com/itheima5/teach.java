package com.itheima5;

public abstract class teach extends  person{
    public teach() {
    }

    public teach(int age, String name) {
        super(age, name);
    }
    public abstract void teach();
}
