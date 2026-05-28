package com.itheima5;

import java.util.Scanner;

public class test12 {
    public static void main(String[] args) {
//        键盘输入两个字符串表示的非负整数，求它们的乘积。
//        注意：需要考虑键盘录入的数据过大，超出int取值范围的
        Scanner sc=new Scanner(System.in);
            System.out.println("请输入第一个字符串：");
            String a1=sc.next();
            System.out.println("请输入第二个字符串：");
            String a2 =sc.next();
            int len1=a1.length();
            int len2=a2.length();
            int result[]=new int [len1+len2];
            for(int i=len1-1;i>=0;i--){
                for(int j=len2-1;j>=0;j--){
                    int n1=a1.charAt(i)-'0';
                    int n2=a2.charAt(j)-'0';
                    int sum=n1*n2+result[i+j+1];
                    result[i+j+1]=sum%10;
                    result[i+j]=sum/10;
                }
            }
            StringBuilder sb=new StringBuilder();
            boolean flag=true;
        for (int i = 0; i < result.length; i++) {
            if(flag&&result[i]==0){
                continue;
            }
            flag=false;
            sb.append(result[i]);
        }
        if(sb.length()==0){
            sb.append('0');
        }
        System.out.println(sb.toString());
    }
}
