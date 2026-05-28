package com.itheima;

public class test {
    public static void main(String[] args) {
        anzhuo a= new anzhuo();
        a.pinpai="小米";
        a.jiage=1999;
        System.out.println(a.pinpai+", "+a.jiage);
        a.call();
        a.message();
        a.nfc();
        ios b=new ios();
        b.pinpai="苹果";
        b.jiage=9999;
        System.out.println(b.pinpai+", "+b.jiage);
        b.call();
        b.message();
        notebook c=new notebook();
        c.pinpai="拯救者";
        c.jiage=9999;
        System.out.println(c.pinpai+", "+c.jiage);
        c.biancheng();
    }
}
