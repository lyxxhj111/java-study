package com.itheima3;

public class test {
//    public static void main(String[] args) {
//        phone a= new phone();
//        a.name="小米";
//        a.price=4999;
//        System.out.println(a.name+"手机原价应付："+a.price);
//        double price = a.getPrice();
//        System.out.println(a.name+"手机折扣后应付："+price);
//        computer b= new computer();
//        b.name="联想";
//        b.price=5999;
//        double price1 =b.getPrice();
//        System.out.println(b.name+"电脑应付："+price1);
            public static void main(String[] args) {
                // 用数组表示五个人的成绩
                int[] scores = {85, 92, 78, 96, 88};

                // 假设第一个人的成绩最高
                int maxScore = scores[0];
                int maxIndex = 0;

                // 遍历数组找出最高分
                for (int i = 1; i < scores.length; i++) {
                    if (scores[i] > maxScore) {
                        maxScore = scores[i];
                        maxIndex = i;
                    }
                }

                // 输出所有人的成绩
                System.out.println("五个人的成绩分别是：");
                for (int i = 0; i < scores.length; i++) {
                    System.out.println("第" + (i + 1) + "个人：" + scores[i] + "分");
                }

                // 输出最高分
                System.out.println("\n最高分是：" + maxScore + "分");
                System.out.println("是第" + (maxIndex + 1) + "个人");
            }
        }

