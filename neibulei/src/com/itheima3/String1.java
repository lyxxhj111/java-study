package com.itheima3;

import java.util.Scanner;

public class String1 {
    public static void main(String[] args) {

// 第一种：直接赋值
// 第二种：new关键字
//public String()
//        空白字符串，不含任何内容
//public String(String original)
//        根据传入的字符串，创建新的字符串对象
//public String(char[] chs)
//        根据字符数组，创建字符串对象
//public String(byte[] chs)
//        根据字节数组，创建字符串对象
        String s1="adsaf";
        System.out.println(s1);

        String s2=new String();
        System.out.println("adas"+s2+"asdf");

        String s3=new String("safs");
        System.out.println(s3);

        char[] chs={'a','b','c'};
        String s4=new String(chs);
        System.out.println(s4);

        byte[] bs={97,98,99};
         String s5=new String(bs);
        System.out.println(s5);
        Scanner sc=new Scanner(System.in);
    }
}
