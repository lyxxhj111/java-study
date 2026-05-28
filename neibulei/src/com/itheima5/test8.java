package com.itheima5;

public class test8 {
    public static void main(String[] args) {
//        给你一个字符串s,由若干单词组成，单词前后用一些空格字符隔开。
//        返回字符串中最后一个单词的长度。
//        单词是指仅由字母组成、不包含任何空格字符的最大子字符串。
        String s = "   fly me   to   the moon  ";
        String s2 =s.trim();
        int count=0;
        int index=s2.lastIndexOf(" ");
        count=s2.length()-index-1;
        System.out.println("最后一个单词长度为："+count);
    }
}
