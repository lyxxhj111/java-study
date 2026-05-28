package com.itheima5;

public class yanjiusheng extends student{
    public yanjiusheng() {
    }

    public yanjiusheng(String name, int age, String nianji) {
        super(name, age, nianji);
    }

    public void study(){
        System.out.println("做研究");
    }

    @Override
    public void sleep(){
        System.out.println("硕士研究生住宿条件升级，在豪华版学生公寓睡觉");
    }
}
