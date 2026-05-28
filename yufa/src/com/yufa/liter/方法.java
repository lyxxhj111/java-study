package com.yufa.liter;
import java.util.Random;
import java.util.Scanner;
public class 方法 {
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5,6,7,8,9,10};
        print(arr);
    }
    public static void print(int arr[] ){
        for(int i=0;i<arr.length;i++){
            if(i==arr.length-1){
                System.out.print(arr[i]);
            }else{
                System.out.print(arr[i]+", ");
            }
        }
    }
}
//        int []arr=new int[10];
//        Random r=new Random();
//        for(int i=0;i<arr.length;){
//            int num=r.nextInt(1,11);
//            if(!get(num,arr)){
//                arr[i]=num;
//                i++;
//            }
//        }
//        for(int i=0;i<arr.length;i++){
//            System.out.print(arr[i]+"  ");
//        }
//    }
//
//    public static boolean get(int num,int arr[]){
//       for(int i=0;i<arr.length;i++){
//           if(num==arr[i]){
//               return true;
//           }
//    }
//    return false;
//}

