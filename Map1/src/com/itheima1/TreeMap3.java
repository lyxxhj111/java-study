package com.itheima1;

import java.awt.geom.AffineTransform;
import java.util.TreeMap;

public class TreeMap3 {
    public static void main(String[] args) {
        String s1="aababcabcdabcde";
        TreeMap<Character,Integer> tm=new TreeMap();
        for (int i = 0; i < s1.length(); i++) {
            char c=s1.charAt(i);
            if(tm.containsKey(c)) {
                int count=tm.get(c);
                count++;
                tm.put(c,count);
            }else{
                tm.put(c,1);
            }
        }
        StringBuilder sb=new StringBuilder();
        tm.forEach((a,b)-> sb.append(a).append("(").append(b).append(")"));
        System.out.println(sb);
    }
}
