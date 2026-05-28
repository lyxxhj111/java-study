package com.itheima8;

public class test {
    public static void main(String[] args) {
//        业务场景：
//        餐厅菜品系统的继承体系构建
//        热菜：
//        属性：菜名、价格、口味、烹饪时间
//        行为：菜品介绍（如："热菜水煮鱼，价格88元，口味麻辣，烹饪时间20分钟，适合重口味食客"）
//        凉菜：
//        属性：菜名、价格、口味、保质期
//        行为：菜品介绍（如："凉菜拍黄瓜，价格10元，口味酸辣，保质期30分钟，适合所有食客"）
        hot h1 = new hot("水煮鱼",88,"麻辣",20);
        System.out.println(h1.getName()+" "+h1.getMoney()+" "+h1.getTaste()+" "+h1.getCooktime());
        h1.present();
        cold c1 = new cold("拍黄瓜",10,"酸辣",30);
        System.out.println(c1.getName()+" "+c1.getMoney()+" "+c1.getTaste()+" "+c1.getBaozhitime());
        c1.present();
    }
}
