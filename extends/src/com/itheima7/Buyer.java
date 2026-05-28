package com.itheima7;

public class Buyer extends AdminStaff{
    public Buyer() {
    }

    public Buyer(String number, String name) {
        super(number, name);
    }
    @Override
    public void work(){
        System.out.println("采购");
    }
}
