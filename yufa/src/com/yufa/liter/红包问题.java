package com.yufa.liter;

import java.util.Random;
public class 红包问题 {
    public static void main(String[] args) {
//        给你两个整数M和N,M表示红包的总额，N表示红包的个数
//        现在又N个人来抽红包，每个人都是随机的，打印每个人领的红包金额
//        注1：每个人最少1分钱
//        注2：每个人领完红包之后，至少预留1*N分钱
//        注3：最后一个人是拿剩余的总额
        int m=100;
        int n=10;
        Random r=new Random();
        if(m<n){
            System.out.println("红包个数不能大于红包总额");
        }else{
            for(int i=1;i<n;i++){
                int money=r.nextInt(m-(n-i))+1;
                m=m-money;
                System.out.printf("第%d个人抢到%.2f元\n",i,money/100.0);
            }
        }
        System.out.println("最后一个人抢到"+m);
    }
}
