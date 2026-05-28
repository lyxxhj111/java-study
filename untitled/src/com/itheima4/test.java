package com.itheima4;

public class test {
    public static void main(String[] args) {
    frog f=new frog("小青", "白色");
        System.out.println(f.getName()+f.getColor());
    f.eat();
    f.swim();
    }
}
    /*
        青蛙Frog
        属性：名字，颜色
        行为：吃虫子，蛙泳
        狗Dog
        属性：名字，颜色
        行为：吃骨头，狗刨
        兔   子Rabbit
        属性：名字，颜色
        行为：吃胡萝卜
*/
