package com.itheima5;

public class test9 {
    public static void main(String[] args) {
//        我们的身份证号码拥有一定的规则：
//        1、2位：省份
//        3、4位：城市
//        5、6位：区县
//        7-14位：出生年、月、日
//        15、16位：所在地派出所
//        17位：性别（奇数男性，偶数女性）
//        18位：个人信息码（随机产生）
//        要求：
//     假设有身份证：321104200801121234，获取人物的出生年月日和性别进行输出。
        String idCard="321104200801121234";
        System.out.println("出生年月日："+idCard.substring(6,10)+"年"+idCard.substring(10,12)+"月"+idCard.substring(12,14)+"日");
        if( idCard.charAt(16)%2==1){
            System.out.println("性别：男");
        }else{
            System.out.println("性别：女");
        }
    }
}
