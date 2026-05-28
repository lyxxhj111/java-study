package com.itheima5;

import java.util.Scanner;

public class test2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        while( true){
            System.out.println("请输入一个字符串：");
            String s=sc.next();
            if(s.equals("拜拜")){
                System.out.println("程序结束");
                break;
            }else{
                StringBuilder sb=new StringBuilder(s);
                sb.reverse();
                String s1=sb.toString();
                System.out.println(s1);
            }
        }
    }
}
