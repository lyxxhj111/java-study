package com.yufa.liter;

import java.util.Scanner;

public class 删除元素 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 2, 4, 5, 6, 7, 8, 9, 10};
        Scanner sc=new Scanner(System.in);
        System.out.println("请输入要删除的元素：");
        int num=sc.nextInt();
        int fast=0;
        int slow=0;
        while(fast<arr.length){
            if(arr[fast]==num){
                fast++;
            }else{
                arr[slow]=arr[fast];
                slow++;
                fast++;
            }
        }
        for (int i = 0; i < slow; i++) {
            System.out.print(arr[i]+"  ");

        }

    }
}
