package com.itheima10;

public class test {
//    业务场景：
//    快递公司需要计算运费，基础快递包含单号String、重量int、收件人String
//    行为：计算快递费（计算规则每公斤10元，不需要考虑小数部分）
//    额外还有两种由基础快递衍生出来的特殊情况
//    同城速递：
//    重新计算快递费，在原有的基础上+10元
//    异地空运：
//    重新计算快递费，在原有的基础上+15元
    public static void main(String[] args) {
    yidi a=new yidi("1001","小王",10);
    System.out.println(a.getDanhao()+" "+a.getName()+" "+a.getZhong());
    a.much();
    }
}
