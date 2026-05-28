package com.yufa.liter;

import java.util.Random;
import java.util.Scanner;

public class 选主席 {
//    学校选举学生会主席，有5个候选人
//    全校1000名同学参与投票（每人一票，可以弃权，或者选1-5号）。
//    投票使用Random模拟。0：弃权，1~5：给对应的候选人投票
//    要求1：
//    统计每个候选人的得票数和得票率，找出得票最多的候选人？
//    要求2：
//    统计弃票数和弃票率是多少？
    public static void main(String[] args) {
        int a[]=new int[6];
        int max=0;
        int winner=0;
        Scanner sc=new Scanner(System.in);
        System.out.println("请输入一共多少人参加投票：");
        int n=sc.nextInt();
        print(a,n);
        for (int i = 1; i <=5; i++) {
            System.out.println("第"+i+"个候选人的票数为："+a[i]);
            System.out.printf("第%d个候选人的票率为：%.2f%%\n",i,a[i]*0.1);
            if(a[i]>max){
                max=a[i];
                winner=i;
            }
        }
        System.out.println("得票数最多为："+winner);
        System.out.println("弃票："+a[0]);
        System.out.printf("弃票率：%.2f%%%n",a[0]*0.1);

    }
    public static void print(int a[],int n){
        Random r=new Random();
        for(int i=0;i<n;i++){
            int b=r.nextInt(6);
            a[b]++;
        }

    }
}
