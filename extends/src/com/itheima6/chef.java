package com.itheima6;

public class chef extends person {
    public chef() {
    }

    public chef(String number, String name, double money) {
        super(number, name, money);
    }
    @Override
    public void work(){
        System.out.println("炒菜");
    }
}
