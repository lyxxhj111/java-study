package com.itheima5;

import java.util.Random;

public class test4 {
    public static void main(String[] args) {
//        打乱字符串的顺序
        String s="abcdefg";
        char[] arr=s.toCharArray();
        Random r=new Random();
        for (int i = 0; i < arr.length; i++) {
            int n=r.nextInt(arr.length);
            char temp=arr[i];
            arr[i]=arr[n];
            arr[n]=temp;
        }
        String s1=new String(arr);
        System.out.println(s1);
    }
}
