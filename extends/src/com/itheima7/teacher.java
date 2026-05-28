package com.itheima7;

public class teacher extends Employee{
    public teacher() {
    }

    public teacher(String number, String name) {
        super(number, name);
    }
    @Override
    public void work(){
        System.out.println("老师"+getName()+"正在工作");
    }
}
