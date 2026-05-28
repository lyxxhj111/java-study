package com.itheima1;

public class 斐波那契额 {
    public static void main(String[] args) {
        System.out.println(fib(1));
    }
    public static int fib(int n){
        if(n<=0||n>=11){
            return -1;
        }
        if(n==10){
            return 1;
        }
        return (fib(n+1)+1)*2;
    }
}
