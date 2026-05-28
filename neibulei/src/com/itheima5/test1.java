package com.itheima5;

public class test1 {
    public static void main(String[] args) {
//        空参
        StringBuilder sb=new StringBuilder();
        sb.append("hello");
        System.out.println( sb);
        sb.append(2434);
        System.out.println(sb);

//        带参
        StringBuilder sb1=new StringBuilder("hello");
        sb1.reverse();
        System.out.println(sb1);
       int b= sb1.length();
        System.out.println(b);
       String c=sb1.toString();
        System.out.println(c);
    }
}
