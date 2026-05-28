package com.itheima1;

import java.util.Arrays;
import java.util.Comparator;

public class test1 {
    public static void main(String[] args) {
        grilfriend g1=new grilfriend("xiao",19,167);
        grilfriend g2=new grilfriend("hui",20,168);
        grilfriend g3=new grilfriend("jin",19,166);
        grilfriend[] arr={g1,g2,g3};
        Arrays.sort(arr, (grilfriend o1, grilfriend o2)-> {
                double a=o1.getAge()-o2.getAge();
                a= a==0?o1.getHeight()-o2.getHeight():a;
                a=a==0?o1.getName().compareTo(o2.getName()):a;
                if(a>0){
                    return 1;
                }else if(a<0){
                    return -1;
                }else{
                    return 0;
                }
        });
        System.out.println(Arrays.toString(arr));
    }
}
