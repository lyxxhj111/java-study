package com.itheima1;

public class 冒泡 {
    public static void main(String[] args) {
        int arr[]=new int[100000];
        for (int i = 0; i < arr.length; i++) {
            arr[i]=(int)(Math.random());
        }
        long l = System.currentTimeMillis();
        maopao(arr);
        long l1 = System.currentTimeMillis();
        System.out.println(l1-l);
    }
    public static void maopao(int[] arr){
        for(int i=0;i<arr.length-1;i++){
            for(int j=0;j<arr.length-1-i;j++){
                if(arr[j]>arr[j+1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }
    }
}
