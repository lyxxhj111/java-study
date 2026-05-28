package com.yufa.liter;

import java.util.Scanner;

public class 计算班级分数 {
//    班主任需要统计10名学生的数学成绩(0-100分)，
//    计算及格率，平均分，并找出最高分。
//    要求1：键盘录入10名学生的成绩，存入数组。超出范围，提示“成绩无效，请重新输入”。
//    要求2：定义方法，求及格人数，根据及格人数，求及格率。
//    要求3：定义方法求总分，根据总分求平均分
//    要求4：定义方法求最大值。
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double arr[] = new double[10];
        for(int i=0;i<arr.length;){
            System.out.println("请输入第"+(i+1)+"位学生的成绩：");
            double a=sc.nextDouble();
            if(a>=0 && a<=100){
                arr[i]=a;
                i++;
            }else{
                System.out.println("成绩无效，请重新输入");
            }
        }
        getCount(arr);
    }
    public static void getCount(double arr[]){
        int count=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>=60){
                count++;
            }
        }
        System.out.println("及格人数为："+count);
        System.out.println("及格率："+(count*1.0/arr.length));
    }
    public static void getSum(double arr[]){
        double sum=0;
        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
        }
        System.out.println("总分为："+sum);
        System.out.println("平均分："+(sum*1.0/arr.length));
    }
    public static void getMax(double arr[]){
        double max=arr[0];
        for(int i=0;i<arr.length;i++){
            if(max<arr[i]){
                max=arr[i];
            }
        }
        System.out.println("最高分为："+max);
    }
}
