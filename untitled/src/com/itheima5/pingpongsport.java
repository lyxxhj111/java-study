package com.itheima5;

public  class pingpongsport extends sport implements speak{
    public pingpongsport() {
    }

    public pingpongsport(int age, String name) {
        super(age, name);
    }
    public void move(){
        System.out.println("练习乒乓球");
    }
    public void speak(){
        System.out.println("乒乓球运动员用英语说：大家好");
    }
}
