package com.itheima4;

public class rabbit extends animal{
    public rabbit() {
    }

    public rabbit(String name, String color) {
        super(name, color);
    }
    //    兔   子Rabbit
//    属性：名字，颜色
//    行为：吃胡萝卜
    public void eat(){
        System.out.println("兔子吃胡萝卜");
    }
}
