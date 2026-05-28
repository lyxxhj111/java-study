package com.itheima5;

import javax.swing.text.StyledEditorKit;

public class test10 {
    public static void main(String[] args) {
//        将一个字符串中所有的整数前后加上符号“*”，
//        其他字符保持不变。连续的数字视为一个整数。
//        数据范围：字符串长度满足1≤n≤100
//        输入描述：
//        输入一个字符串
//        输出描述：
//        字符中所有出现的数字前后加上符号“*”，其他字符保持不变
        String str = "a1b2c3d4e5f6g7h8i9j10k11l12m13n14o15p16q17r18s19t20u21v22w23x24y25z26";
        StringBuilder sb = new StringBuilder(str);
        for(int i=str.length()-1;i>=0;i--){
            char c=str.charAt(i);
            if(c>='0'&&c<='9'){
                if(i== sb.length()-1||!(sb.charAt(i+1)>='0'&&sb.charAt(i+1)<='9')){
                    sb.insert(i+1,"*");
                }
                if(i==0||!(sb.charAt(i-1)>='0'&&sb.charAt(i-1)<='9')){
                    sb.insert(i,"*");
                }
            }
        }
        System.out.println(sb);
    }
}