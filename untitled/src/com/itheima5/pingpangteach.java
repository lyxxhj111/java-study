package com.itheima5;

public class pingpangteach extends teach implements speak{
    public pingpangteach() {
    }

    public pingpangteach(int age, String name) {
        super(age, name);
    }
    public void teach(){
        System.out.println("教打乒乓球");
    }

    @Override
    public void speak() {
        System.out.println("乒乓球教练用英语说：大家好");

    }
}
