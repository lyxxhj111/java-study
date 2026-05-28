package com.itheima1;

public class 递归 {
    public static void main(String[] args) {
        System.out.println(test(5));


    }
    public static  int test(int n){
        if(n==1){
            return 1;
        }else{
            return n*test(n-1);
        }
    }
}
