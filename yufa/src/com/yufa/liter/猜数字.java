package com.yufa.liter;
import java.util.Scanner;
import java.util.Random;
public class 猜数字 {
    public static void main(String[] args) {
        Random r = new Random();
        int a = r.nextInt(100);
        System.out.println("要猜的的数字是："+a);
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入数字");
        int b = sc.nextInt();
        int c=0;
        while(true){
            if(a==b){
                System.out.println("恭喜你猜对了");
                break;
            }else if(a>b){
                System.out.println("你输入的数字小了");
                b = sc.nextInt();
                c++;
            }else{
                System.out.println("你输入的数字大了");
                b = sc.nextInt();
                c++;
            }
            if(c==5){
                System.out.println("要猜的数在"+(a+5)+"-"+(a-5)+"以内");
            }else if(c==7){
                System.out.println("7次都没猜中，数字为："+a+" 请退出");
                break;
            }
        }

    }
}
