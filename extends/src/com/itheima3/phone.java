package com.itheima3;

public class phone extends dianqi{
    @Override
    public double getPrice() {
        double price1 = super.getPrice();
        return price1*0.9;
    }
}
