package com.yufa.liter;

import java.util.Scanner;

//某快递公司的运费规则如下（首重1kg,超出部分按kg计算，不足1kg按1kg算）：
//首重1kg:10元；
//超出1-5kg:每kg加2元；
//超出5kg以上：每kg加1.5元。
//键盘录入小数，表示用户快递的重量，计算最终的结果
//要求1：快递重量必须大于0，否则重新输入
//要求2：不同价位的计算，单独定义一个方法
public class 算快递邮费 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入快递的重量：");
        double weight = sc.nextDouble();
        while(weight<=0){
            System.out.println("请输入正确的重量：");
            weight = sc.nextDouble();
        }
        if(weight<=1){
            one(weight);
        }else if(weight>1&&weight<=6){
            two(weight);
        }else if(weight>6){
            three(weight);
        }
    }
    public static void one(double weight){
        System.out.println("快递运费为："+10);
    }
    public static void two(double weight){
        int num=(int)(weight-1);
        if(weight-1>num){
            num++;
        }
        double price = (num-1)*2+10;
        System.out.println("快递运费为："+price);
    }
    public static void three(double weight){
        int num=(int)(weight-6);
        if(weight-6>num){
            num++;
        }
        double price = num*1.5+20;
        System.out.println("快递运费为："+price);
    }
}
