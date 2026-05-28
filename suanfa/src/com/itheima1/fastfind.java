package com.itheima1;

public class fastfind {
    public static void main(String[] args) {
//        生成一个乱序的数组
        int arr[]={15,41,6,4,3,1,15,31,51,74};
        fastfind(arr,0,arr.length-1);
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+"  ");
        }
    }
    public static void fastfind(int []arr,int i,int j) {

        int start = i;
        int end = j;
        int b = arr[i];
        if (i>=j) {
            return;
        }
        while (start < end) {
            while (true) {
                if (start >= end || arr[end] < b) {
                    break;
                }
                end--;
            }
            while (true) {
                if (start >= end || arr[start] > b) {
                    break;
                }
                start++;
            }
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
        }
        int temp = arr[i];
        arr[i] = arr[start];
        arr[start] = temp;
        fastfind(arr, i, start - 1);
        fastfind(arr, start + 1, j);
    }


}
