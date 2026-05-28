package com.itheima6;

public class manager extends person{
    private double price;
    public manager() {

    }
    public manager(String number, String name, double money, double price) {
        super(number, name, money);
        this.price = price;
    }
    @Override
    public void work(){
        System.out.println("管理他人");
}

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}


