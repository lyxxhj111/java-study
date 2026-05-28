package com.itheima5;

import java.util.Random;

public class test11 {
    public static void main(String[] args) {
//        验证码的内容：可以是小写字母，也可以是大写字母，还可以是数字
//        验证码的规则：
//        长度为5
//        内容中是四位字母，1位数字。
//        其中数字只有1位，但是可以出现在任意的位置。
        char[] arr=new char[52];
        for (int i = 0; i < arr.length; i++) {
            if (i<26){
                arr[i]=(char)('a'+i);
            }else{
                arr[i]=(char)('A'+i-26);
            }
        }
        Random r=new Random();
        char[] s=new char[5];
        for (int i = 0; i < 4; i++) {
           s[i]= arr[r.nextInt(arr.length)];
        }
        s[s.length-1] = (char)(r.nextInt(10)+'0');
        int n=r.nextInt(s.length);
        char a=s[s.length-1];
        s[s.length-1]=s[n];
        s[n]=a;
        String s1=new String(s);
        System.out.println(s1);
    }
}
