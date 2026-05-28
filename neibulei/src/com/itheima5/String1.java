package com.itheima5;

import java.util.Scanner;

public class String1 {
    public static void main(String[] args) {
//////      只保留用户名的第一个字符，后面用三个**替代
////        Scanner sc=new Scanner(System.in);
////        System.out.println("请输入用户名:");
////        String name=sc.next();
//////        1.
////        String newName= name.substring(0,1)+"***";
//////        2.
////        String newName2=name.charAt(0)+"***";
////        System.out.println("新名字为：");
////        System.out.println(newName);
//
//
//
////        String replace(旧值，新值)替换
////        注意点：只有返回值才是替换之后的结果
////        需求：
////        过滤玩游戏中骂人的脏话
//        String arr[]={"傻逼","傻叉","煞笔"};
//        Scanner sc=new Scanner(System.in);
//        System.out.println("请输入内容:");
//        String content=sc.next();
//        for (int i = 0; i < arr.length; i++) {
//            content=content.replace(arr[i],"***");
//
//        }
//        System.out.println("过滤后的内容是：");
//        System.out.println(content);
        String s="asfsadf";
//是否包含
//        contains
        boolean b=s.contains("s");
//判断开头、结尾
//startswith/endswith
        boolean b1=s.startsWith("a");
        boolean b2=s.endsWith("f");
        System.out.println(b1);
        System.out.println(b2);
//        查找
//indexof(int ch)
//lastIndexof(int ch)
        int index=s.indexOf("s");
        int index1=s.lastIndexOf("s");
        System.out.println(index);
        System.out.println(index1);
//判断是否为空
//isEmpty()
        boolean b3=s.isEmpty();
        System.out.println(b3);
//转字符数组
//toCharArray()
        char[] chs=s.toCharArray();
        for (int i = 0; i < chs.length; i++) {
            System.out.println(chs[i]);
        }

//大小写转换
//toUpperCase(). toLowerCase()
        String s1=s.toUpperCase();
        System.out.println(s1);
        String s2=s.toLowerCase();
        System.out.println(s2);
//去除头尾空格
//trim()
        String s3=s.trim();
    }
}

























