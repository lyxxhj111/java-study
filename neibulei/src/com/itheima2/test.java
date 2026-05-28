package com.itheima2;

public class test {
    public static void main(String[] args) {
//        swim s=new student();
//        test(s);
//        test(new swim(){
//            public void swim(){
//                System.out.println("swim");
//            }
//        });
        swim s1=new swim(){
            public void swim(){
                System.out.println("swim");
            }
        };
        s1.swim();
    }
    public static void test(swim s){
        s.swim();
    }
}
