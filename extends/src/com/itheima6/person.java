package com.itheima6;

public class person {
    private String number;
    private String name;
    private double money;

//构造方法
    public person() {
    }
    public person(String number, String name, double money) {
        this.number = number;
        this.name = name;
        this.money = money;
    }

//    get和set

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getMoney() {
        return money;
    }

    public void setMoney(double money) {
        this.money = money;
    }
    public void work(){
        System.out.println("工作");
    }

    public void eat(){
        System.out.println("吃米饭");
    }
}
