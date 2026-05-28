package com.itheima7;

public class Maintainer extends AdminStaff{
    public Maintainer() {
    }

    public Maintainer(String number, String name) {
        super(number, name);
    }
    @Override
    public void work(){
        System.out.println("维护设备");
    }
}
