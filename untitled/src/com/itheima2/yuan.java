package com.itheima2;

public class yuan extends xingzhuang{
    private final double pi=3.14;
    private double r;

    public yuan() {
    }

    public yuan(double r) {
        this.r = r;
    }

    public double getPi() {
        return pi;
    }

    public double getR() {
        return r;
    }

    public void setR(double r) {
        this.r = r;
    }

    public void zhouchang() {
        System.out.println("周长是："+2*pi*r);
    }
    public void mianji(){
        System.out.println("面积是："+pi*r*r);
    }
}
