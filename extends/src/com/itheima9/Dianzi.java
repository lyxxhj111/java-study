package com.itheima9;

public class Dianzi extends Product{
    private String pinpai;
    private String xinghao;

    public Dianzi() {
    }

    public Dianzi(String name, double price, String pinpai, String xinghao) {
        super(name, price);
        this.pinpai = pinpai;
        this.xinghao = xinghao;
    }

    public String getPinpai() {
        return pinpai;
    }

    public void setPinpai(String pinpai) {
        this.pinpai = pinpai;
    }

    public String getXinghao() {
        return xinghao;
    }

    public void setXinghao(String xinghao) {
        this.xinghao = xinghao;
    }

    @Override
    public void showlnfo() {
        System.out.println("电子产品：");
        super.showlnfo();
        System.out.println("商品名称："+getName()+" 价格："+getPrice()+" 品牌："+pinpai+" 型号："+xinghao);
    }
}
