package com.itheima4;

public  abstract class animal {
//    青蛙Frog
//    属性：名字，颜色
//    行为：吃虫子，蛙泳
//            狗Dog
//    属性：名字，颜色
//    行为：吃骨头，狗刨
//    兔   子Rabbit
//    属性：名字，颜色
//    行为：吃胡萝卜
    private String name;
    private String color;
    public animal() {
        super();
    }
    public animal(String name, String color) {
        super();
        this.name = name;
        this.color = color;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
    public  abstract void eat();
}
