package com.itheima10;

public class tongcheng extends yunfei{
    public tongcheng() {
    }

    public tongcheng(String people, String yunfei, int zhong) {
        super(people, yunfei, zhong);
    }
    @Override
    public void much(){
        System.out.println(getZhong()*10+10);
    }
}
