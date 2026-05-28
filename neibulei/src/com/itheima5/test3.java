package com.itheima5;

import java.util.Scanner;

public class test3 {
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
        int n=1;
        String s1="";
        for (int i = 0; i < s.length();) {
            if(n<=8){
            s1+=s.charAt(i);
            n++;
                i++;
            }else{
                System.out.println(s1);
                s1="";
                n=1;
            }
        }
        while(n<=8){
            s1+="0";
            n++;
        }
        System.out.println(s1);
    }
}
