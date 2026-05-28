package com.itheima10;

public class yunfei {
    private String danhao;
    private int zhong;
    private String people;

    public yunfei() {
    }

    public yunfei(String danhao, String people, int zhong) {
        this.people = people;
        this.danhao = danhao;
        this.zhong = zhong;
    }

    public String getName() {
        return people;
    }

    public void setName(String people) {
        this.people = people;
    }

    public String getDanhao() {
        return danhao;
    }

    public void setDanhao(String yunfei) {
        this.danhao = danhao;
    }

    public int getZhong() {
        return zhong;
    }

    public void setZhong(int zhong) {
        this.zhong = zhong;
    }
    public void much(){
        System.out.println("快递费为："+zhong*10);
    }
}
