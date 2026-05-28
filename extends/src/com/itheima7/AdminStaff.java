package com.itheima7;

public class AdminStaff extends Employee{
    public AdminStaff() {
    }

    public AdminStaff(String number, String name) {
        super(number, name);
    }
    @Override
    public void work() {
        System.out.println("管理员"+super.getName()+"正在管理");
    }
}
