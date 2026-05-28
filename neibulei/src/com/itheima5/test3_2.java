package com.itheima5;

import java.util.Scanner;

public class test3_2 {
    public static void main(String[] args) {
        //        键盘录入任意字符串，请按长度为8拆分每个输入字符串并进行输出
//        长度不是8整数倍的字符串请在后面补数字0，空字符串不处理。
//        举例：
//        输入：abcdabcda
//        输出：第一行：abcdabcd
//        第二行：a0000000
        Scanner sc=new Scanner(System.in);
        System.out.println("请输入一个字符串：");
        String s=sc.next();
        int listlength=s.length()%8;
        int count=8-listlength;
        if(count!=0){
            String len="00000000".substring(0,count);
            s=s+len;
        }
        for(int i=0;i<s.length();i+=8){
            System.out.println(s.substring(i,i+8));
        }
    }
}
