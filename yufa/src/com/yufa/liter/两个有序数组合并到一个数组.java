package com.yufa.liter;

public class 两个有序数组合并到一个数组 {
    public static void main(String[] args){
        int a[]={1,3,5,7,9};
        int b[]={2,4,6,8,10};
        int c[]=new int[a.length+b.length];
        int i=0,j=0,k=0;
        while(i<a.length&&j<b.length){
            if(a[i]<b[j]){
                    c[k]=a[i];
                    i++;
            }else{
                c[k]=b[j];
                j++;
            }
            k++;
        }
        while(i<a.length){
            c[k]=a[i];
            i++;
            k++;
        }
        while(j<b.length){
            c[k]=b[j];
            j++;
            k++;
        }
        for(int m=0;m<c.length;m++){
            System.out.println(c[m]);
        }
    }
}
