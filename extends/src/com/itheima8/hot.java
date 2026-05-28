package com.itheima8;

public class hot extends cook{
    private  int cooktime;
    public hot() {

    }
    public hot( String name, int money,String taste, int cooktime) {
        super(money, name, taste);
        this.cooktime = cooktime;
    }

    public int getCooktime() {
        return cooktime;
    }

    public void setCooktime(int cooktime) {
        this.cooktime = cooktime;
    }
    public void present(){

        System.out.println("热菜"+getName()+"，价格"+getMoney()+"，口味"+getTaste()+"，烹饪时间"+cooktime+"分钟，适合重口味食客");
    }
}
