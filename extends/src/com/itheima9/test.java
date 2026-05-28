package com.itheima9;

public class test {
    public static void main(String[] args) {
//        业务场景：
//        某电商平台需要管理商品，基础商品包含名称、价格
//        行为：showlnfo()展示所有的属性
//        要求子类按照要求，扩展特有属性
//        电子产品：
//        增加品牌、型号
//        行为：打印名称，价格，品牌，型号等所有属性
//        服装：
//        增加尺寸、颜色
//        行为：打印名称，价格，尺寸，颜色等所有属性
        Dianzi a=new Dianzi("手机",5000,"华为","P30");
        a.showlnfo();
    }
}
