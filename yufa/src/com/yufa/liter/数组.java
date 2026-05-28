package com.yufa.liter;
import java.util.Random;
import java.util.Scanner;
public class 数组 {
    public static void main(String[] args) {
    int nums[]={1,2,3,4,5,6,7,8,9,10};
    Scanner sc=new Scanner(System.in);
    System.out.println("数组为：");
    for(int i=0;i<nums.length;i++){
        System.out.print(nums[i]+"  ");
    }
    System.out.println("请输入两数相加的数字：");
    int a=sc.nextInt();
    for(int i=0;i<nums.length;i++){
        for(int j=i+1;j<nums.length;j++){
            if(nums[i]+nums[j]==a){
                System.out.println("两个数是："+i+"和"+j);
            }
        }
    }




//        去除递增数组中重复元素
//        输出10个1-100的随机数，并且不能重复
//        int arr[]=new int[10];
//        Random r = new Random();
//        for(int i=0;i<arr.length;){
//            int num=r.nextInt(1,100);
//            int count =0;
//            for(int j=0;j<arr.length;j++){
//                if(num==arr[j]){
//                    count++;
//                    break;
//                }
//            }
//            if(count==0);
//            arr[i]=num;
//            i++;
//        }
//        数组的随机排序
//        Random r = new Random();
//        int arr[]={12,85,14,68,47,42,98,45};
//        for (int i = 0; i < arr.length; i++) {
//            int index=r.nextInt(arr.length);
//            int temp=arr[i];
//            arr[i]=arr[index];
//            arr[index]=temp;
//        }
//        for (int i = 0; i < arr.length; i++) {
//            System.out.println(arr[i]);
//        }
//
//        算最大值和最小值
//        int max=arr[0];
//        int min=arr[0];
//        for(int i=0;i<arr.length;i++){
//            if(max<arr[i]){
//                max=arr[i];
//            }
//            if(min>arr[i]){
//                min=arr[i];
//            }
//        }
//        System.out.println("最大值为："+max);
//        System.out.println("最小值为："+min);
    }
}
