package com.itheima5;

public class test5 {
    public static void main(String[] args) {
//        定义两个字符串，记录为非负整数，求它们的和。
//        输入："12395"和"133"，输出："12528"
//        注意：需要数据过大，超出int取值范围的情况
       String s1="9999";
       String s2="9999";
       char arr1[]=s1.toCharArray();
       char arr2[]=s2.toCharArray();
       int len=Math.max(arr1.length, arr2.length);
       int a1[]=arr(arr1,len);
       int a2[]=arr(arr2,len);
       int a3[]=new int[len+1];
       int carry=0;
        for (int i = len-1; i >= 0; i--) {
            int temp=a1[i]+a2[i]+carry;
            a3[i+1]=temp%10;
            carry=temp/10;
        }
        a3[0]=carry;
        StringBuilder sb=new StringBuilder();
        if(carry!=0){
            sb.append(a3[0]);
        }
            for (int i = 1; i <= len; i++) {
                sb.append(a3[i]);
            }
        System.out.println( sb);



    }

    public static int[] arr(char arr[],int len){
        int a[]=new int[len];
        int index=len-1;
        for (int i = arr.length-1; i >= 0; i--) {
            int temp=arr[i]-'0';
            a[index--]=temp;
        }
        return a;
    }
}
