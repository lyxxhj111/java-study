package com.yufa.liter;
import java.util.Scanner;
public class 数组查找 {
    public static void main(String[] args) {
//        给定一个递增的有序数组和一个目标值，在数组中找到目标值，打印其索引。
//        如果目标值不存在于数组中，打印应插入的位置
        int arr[] = {1, 2, 4, 5, 7, 8, 10};
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入要查找的数字：");
        int a = sc.nextInt();
        int left=0;
        int rigth=arr.length-1;
        int mid=arr.length-1;
        while(left<=rigth){
            mid=left+(rigth-left)/2;
            if(arr[mid]==a){
                System.out.println("数字"+a+"在数组中的索引为："+mid);
                break;
            }else if(arr[mid]>a){
                rigth=mid-1;
            }else{
                left=mid+1;
            }
        }
        if(left>rigth){
            System.out.println("数字"+a+"在数组中不存在，应插入的位置索引为："+left);
        }


//        int arr[] = {1, 2, 4, 5, 7, 8, 10};
//        Scanner sc = new Scanner(System.in);
//        System.out.println("请输入要查找的数字：");
//        int a = sc.nextInt();
//        int i = 0;
//        for (i = 0; i < arr.length; i++) {
//            if (arr[i] >= a) {
//                System.out.println("数字" + a + "在数组中的索引为：" + i);
//                break;
//            }
//        }
//        if (i == arr.length) {
//            System.out.println("数字" + a + "在数组中不存在，应插入的位置索引为："+arr.length);
//        }
    }
}
