package com.itheima3;

public class dog extends animal{
    public dog() {
    }

    public dog(int age, String color) {
        super(age, color);
    }
    public void eat(String something){
        System.out.println(getAge()+"岁的"+getColor()+"色小狗吃"+something);
    }
    public void lookHome(){
        System.out.println("小狗看家");
    }
}
