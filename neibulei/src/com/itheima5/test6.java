package com.itheima5;

public class test6 {
    public static void main(String[] args) {
        String a="17332917692";
        String b=a.substring(0,3)+"****"+a.substring(7,11);
        System.out.println(b);
        String c="3433058394@qq.com";
        String d=c.replace(c.substring(1,c.lastIndexOf("@")),"***");
        System.out.println(d);
    }
}
