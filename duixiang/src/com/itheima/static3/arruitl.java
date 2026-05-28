package com.itheima.static3;

public class arruitl {
    //    需求：
//    在实际开发中，经常会遇到一些数组使用的工具类。
//    请按照如下要求编写一个数组的工具类完成以下需求：
//            1.提供一个方法printArr,用于遍历数组。
//    格式如下：[10,20,50,34,100]（只考虑整数数组）
//            2.提供一个方法getAverage,用于返回平均分。（只考虑整数数组）
    private arruitl() {
    }

    public static void printarr(int arr[]) {
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) {
            if (i == arr.length - 1) {
                System.out.println(arr[i] + "]");
            } else {
                System.out.print(arr[i] + ",");
            }
        }
    }

    public static double getAverage(int[] arr) {
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        return sum *1.0/ arr.length;
    }
}
