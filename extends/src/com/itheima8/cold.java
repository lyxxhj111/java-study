package com.itheima8;

public class cold extends cook{
    private  int baozhitime;

    public cold() {

    }

    public cold(String name, int money, String taste, int baozhitime) {
        super(money, name, taste);
        this.baozhitime = baozhitime;
    }

    public int getBaozhitime() {
        return baozhitime;
    }

    public void setBaozhitime(int baozhitime) {
        this.baozhitime = baozhitime;
    }

    @Override
    public void present() {
        System.out.println("凉菜"+getName()+"价格"+getMoney()+"口味"+getTaste()+"保质期"+getBaozhitime());
    }
}
