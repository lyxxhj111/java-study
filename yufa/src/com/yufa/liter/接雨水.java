package com.yufa.liter;

public class 接雨水 {
//给定n个非负整数表示每个宽度为1的柱子的高度图，计算按此排列的柱子，下雨之后能接多少雨水
//输入：height=[0,1,0,2,1,0,1,3,2,1,2,1]
//输出：6
//解释：下面是由数组[0,1,0,2,1,0,1,3,2,1,2,1]表示的高度图，在这种情况下，可以接6
//个单位的雨水（蓝色部分表示雨水）
    public static void main(String[] args) {
        int arr[]={0,1,0,2,1,0,1,3,2,1,2,1};
        int leftarr[]=new int[arr.length];
        int rightarr[]=new int[arr.length];
        int max=arr[0];

//        左边
        for(int i=0;i<arr.length;i++){
            if(arr[i]>max){
                max=arr[i];
                leftarr[i]=max;
            }else{
                leftarr[i]=max;
            }
        }
        for (int i = 0; i < leftarr.length; i++) {
            System.out.print(leftarr[i]+"  ");
        }
        System.out.println();

//        右边
        max=arr[arr.length-1];
        for (int i = 0; i < arr.length; i++) {
            if(arr[arr.length-1-i]>max){
                max=arr[arr.length-1-i];
                rightarr[arr.length-1-i]=max;
            }else{
                rightarr[arr.length-1-i]=max;
            }
            }
        for (int i = 0; i < rightarr.length; i++) {
            System.out.print(rightarr[i]+"  ");
        }
        System.out.println();
        int smallarr[] =new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            if(leftarr[i]<rightarr[i]){
                smallarr[i]=leftarr[i];
            }else{
                smallarr[i]=rightarr[i];
            }
        }
        int sum=0;
        for (int i = 0; i < smallarr.length; i++) {
            sum+=smallarr[i];
        }
        for (int i = 0; i < smallarr.length; i++) {
            sum=sum-arr[i];
        }
        System.out.println("总雨水为："+sum);
    }
}

