package com.itheima8;

public class cook {
    private String name;
    private int money;
    private String taste;

    public cook() {
    }

    public cook(int money, String name, String taste) {
        this.money = money;
        this.name = name;
        this.taste = taste;
    }

    public int getMoney() {
        return money;
    }

    public void setMoney(int money) {
        this.money = money;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getTaste() {
        return taste;
    }

    public void setTaste(String taste) {
        this.taste = taste;
    }
    public void present(){
        System.out.println();
    }
}
