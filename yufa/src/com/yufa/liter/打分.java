package com.yufa.liter;
import java.util.Random;
import java.util.Scanner;
public class 打分 {
    public static void main(String[] args){
        Random r = new Random();
        Scanner sc = new Scanner(System.in);
        int arr[]=new int[5];
        for(int i=0;i<arr.length;i++){
            arr[i]=r.nextInt(101);
            System.out.print(arr[i]+"  ");
//            arr[i]=sc.nextInt();
//            if(arr[i]<=0&&arr[i]>=100){
//                System.out.println("请输入正确的分数：");
//                arr[i]=sc.nextInt();
//            }
        }
        System.out.println();
        System.out.println("平均分为:" + print(arr));
    }
    public static double print(int arr[]){
        int sum=0;
        int max=arr[0];
        int min=arr[0];
        int a=0;
        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
            if(max<arr[i]){
                max=arr[i];
            }else if(min>arr[i]){
                min=arr[i];
            }
        }
        System.out.println("总分为："+sum);
        a= (sum-max-min)/(arr.length-2);
        return a;
    }
}
