package com.itheima9;

public class clothes extends Product {
    private String size;
    private String color;

    public clothes() {

    }

    public clothes(String name, double price, String color, String size) {
        super(name, price);
        this.color = color;
        this.size = size;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    @Override
    public void showlnfo() {
        System.out.println("服装：");
        super.showlnfo();
        System.out.println("商品名称：" + getName() + " 价格：" + getPrice() + " 颜色：" + color + " 尺寸：" + size);
    }
}
