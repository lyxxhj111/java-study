package com.itheima2;

public class chang extends xingzhuang{
    private int kuan;
    private int gao;
    public chang() {
    }

    public chang(int gao, int kuan) {
        this.gao = gao;
        this.kuan = kuan;
    }

    public int getGao() {
        return gao;
    }

    public void setGao(int gao) {
        this.gao = gao;
    }

    public int getKuan() {
        return kuan;
    }

    public void setKuan(int kuan) {
        this.kuan = kuan;
    }
    public void zhouchang(){
        System.out.println("长方形周长为："+(this.gao+this.kuan)*2);
    }
    public void mianji(){
        System.out.println("长方形面积为："+this.gao*this.kuan);
    }

}
