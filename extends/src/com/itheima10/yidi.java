package com.itheima10;

public class yidi extends yunfei {
    public yidi() {
    }

    public yidi(String people, String yunfei, int zhong) {
        super(people, yunfei, zhong);
    }

    public void much() {
        System.out.println("快递费为：" + (getZhong() * 10 + 15));
    }
}