package com.yufa.liter;

import java.util.Scanner;

public class if语句 {
    public static void main(String[] args) {
//      第一天是1 第二天是2 第三天是4 第四天是8 一共64天,
        Scanner sc=new Scanner(System.in);
        System.out.println("请输入数字：");
        int n=sc.nextInt();
        int sum=0;
        while(n>0){
            sum+=n;
            n--;
        }
        System.out.println(sum);
    }
}
