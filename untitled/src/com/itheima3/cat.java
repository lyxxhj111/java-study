package com.itheima3;

public class cat extends animal{
    public cat() {
    }

    public cat(int age, String color) {
        super(age, color);
    }
    public void eat(String something){

           System.out.println(getAge()+"岁的"+getColor()+"色小猫吃"+something);
}
    public void catchMouse(){
        System.out.println("小猫抓老鼠");
    }
}
