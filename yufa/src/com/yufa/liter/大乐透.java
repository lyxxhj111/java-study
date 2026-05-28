package com.yufa.liter;

import java.util.Random;
import java.util.Scanner;

public class 大乐透 {
//    彩票规则：
//    前区：1~35选5个号码（唯一）
//    后区：1~12选2个号码（唯一）
//    跨区可重复
//    中奖规则：
//    一等奖：5+2
//    二等奖：5+1
//    三等奖：5+0/4+2
//    四等奖：4+1/3+2
//    五等奖：4+0/3+1/2+2
//    六等奖：3+0/1+2/2+1/0+2
    public static void main(String[] args) {
//      中奖号
        int[] a1 = new int[7];

//      自己买的彩票
        int[] a2 = new int[7];

//      输出中奖号并打印
        creat(a1);
        print(a1);

//      自己写一下买的号并打印
        buy(a2);
        print(a2);
        int count1=count(a1,a2,0,4);
        System.out.println("前区中奖个数："+count1);
        int count2=count(a1,a2,5,6);
        System.out.println("后区中奖情况："+count2);
//        判断中奖
        System.out.println("中奖情况：");
        if(count1==5&&count2==2){
            System.out.println("一等奖");
        }else if(count1==5&&count2==1){
            System.out.println("二等奖");
        }else if(count1==5&&count2==0||count1==4&&count2==2){
            System.out.println("三等奖");
        }else if(count1==4&&count2==1||count1==3&&count2==2){
            System.out.println("四等奖");
        }else if(count1==4&&count2==0||count1==3&&count2==1||count1==2&&count2==2){
            System.out.println("五等奖");
        }else if(count1==3&&count2==0||count1==1&&count2==2||count1==2&&count2==1||count1==0&&count2==2){
            System.out.println("六等奖");
        }else{
            System.out.println("未中奖");
        }
    }
//    判断中有几个中奖
    public static int count(int a1[],int a2[],int start,int end){
        int count=0;
        for(int i=start;i<=end;i++){
            for(int j=start;j<=end;j++){
                if(a2[i]==a1[j]){
                    count++;
                }
            }
        }
        return count;
    }
//    中奖的彩票
    public static void creat(int a1[]){
        Random r=new Random();
        int j;
//        前区
        for(int i=0;i<5;){
            int a=r.nextInt(1,36);
            for(j=0;j<i;j++){
                if (a == a1[j]) {
                    break;
                }
                }
            if(j==i){
                a1[i]=a;
                i++;
            }
        }

//       后区
        for(int i=5;i<7;){
            int b=r.nextInt(1,13);
            for(j=5;j<i;j++){
                if (b == a1[j]) {
                    break;
                }
            }
            if(j==i){
                a1[i]=b;
                i++;
            }
        }
    }
//    自己买的彩票
    public static void buy(int a2[]){
        int j;
//        前区
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入前区号码(1-35)：");
        for (int i = 0; i < 5; ) {
            int a = sc.nextInt();
            if (a <= 0 || a >= 36) {
                System.out.println("请输入正确的数字");
            } else {
                for ( j = 0; j < i; j++) {
                    if (a == a2[j]) {
                        System.out.println("请勿重复输入");
                        break;
                    }
                }
                if(j==i){
                    a2[i] = a;
                    i++;
                }

            }
        }
//        后区
        System.out.println("请输入后区号码(1-12)：");
        for (int i = 5; i < 7; ) {
            int b = sc.nextInt();
            if(b<=0||b>=13){
                System.out.println("请输入正确的数字");
            }else{
                for ( j = 5; j < i; j++) {
                    if (b == a2[j]) {
                        System.out.println("请勿重复输入");
                        break;
                    }
                }
                if(j==i) {
                    a2[i] = b;
                    i++;
                }
            }
        }
    }
    public static void print(int a[]){
        System.out.print("[");

        for (int i = 0; i < a.length; i++) {
            if(i==a.length-1){
            System.out.print(a[i]);
        }else{
                System.out.print(a[i]+", ");
            }
        }
        System.out.print("]");
        System.out.println();
    }
}