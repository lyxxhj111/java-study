package com.itheima.final1;

public class 圆 {
    private double radii;
    private final double PI=3.14;

    public 圆() {
    }

    public 圆(double radii) {
        this.radii = radii;
    }

    public double getRadii() {
        return radii;
    }

    public void setRadii(double radii) {
        this.radii = radii;
    }

    public double getPI() {
        return PI;
    }
//    圆的面积
    public double getArea(){
        return PI*radii*radii;
    }
//    圆的周长
    public double getLength(){
        return PI*radii*2;
    }
}
