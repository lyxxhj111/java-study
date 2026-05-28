package com.yufa.liter;

public class 俩数组找中位数 {
    public static void main(String[] args) {
        int a[]={1,2,3,4,5,6,7,8,9,10};
        int b[]={11,12,13,14,15,16,17,18,19,20};
        getMid(a,b);
    }
    public static void getMid(int a[],int b[]){
        int c[]=new int[a.length+b.length];
        int i=0,j=0,k=0;
        while(i<a.length&&j<b.length){
            if(a[i]<b[j]){
                c[k++]=a[i++];
            }else {
                c[k++]=b[j++];
            }
        }
        while(i<a.length){
            c[k++]=a[i++];
        }
        while(j<b.length){
            c[k++]=b[j++];
        }
        for (k = 0; k <c.length ; k++) {
            System.out.print(c[k]+" ");
        }
        System.out.println();
        int len=c.length;
        double mid=0;
        if(len%2==0){
            mid=(c[len/2]+c[len/2-1])/2.0;
        }else{
            mid=c[len/2];
        }
       System.out.println("中位数是："+mid);
    }
}
