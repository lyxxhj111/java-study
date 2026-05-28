package com.itheima.enum1;

public enum dingdan {
//    这个类所有的对象
//        电商项目中，订单的状态只有以下6种，请编写代码实现
//        待支付 PAYMENT PENDING
//        处理中 PROCESSING
//        已发货 SHIPPED
//        配送中 OUT FOR DELIVERY
//        已送达 DELIVERED
//        已取消 CANCELLED
    PAYMENT_PENDING("待支付"),
    PROCESSING("处理中"),
    SHIPPED("已发货"),
    OUT_FOR_DELIVERY("配送中"),
    DELIVERED("已送达"),
    CANCELLED("已取消");
    private String name;

     private dingdan(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
