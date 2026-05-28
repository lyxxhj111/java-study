package com.itheima1;

import java.util.*;

public class HashMapTest2 {
    public static void main(String[] args) {
//        某个班级80名学生，现在需要组成秋游活动，
//        班长提供了四个景点依次是(A、B、C、D),
//        每个学生只能选择一个景点，请统计出最终哪个景点想去的人数最多。
        String[] arr={"A","B","C","D"};
        ArrayList< String> list=new ArrayList<>();
        Random r=new Random();
        for (int i = 0; i < 80; i++) {
           int index = r.nextInt(arr.length);
           list.add(arr[index]);
        }
        HashMap<String,Integer> hm=new HashMap<>();
        for (String name : list) {
            if(hm.containsKey(name)) {
                int count=hm.get(name);
                count++;
                hm.put(name,count);
            }
                else{
                hm.put(name,1);
                }
            }
        System.out.println(hm);
        int max=0;
        Set<Map.Entry<String, Integer>> e = hm.entrySet();
        for (Map.Entry<String, Integer> Sin : e) {
            if(Sin.getValue()>max){
                max=Sin.getValue();
            }
        }
        System.out.println("最多人数是："+max);
        for (Map.Entry<String, Integer> Sin : e) {
            if(Sin.getValue()==max){
                System.out.println(Sin.getKey());
            }
        }

    }
    }
