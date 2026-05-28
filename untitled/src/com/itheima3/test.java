package com.itheima3;

public class test {
    public static void main(String[] args) {
//    1.定义狗类
//    属性：年龄，颜色
//    行为：eat(String something)(something表示吃的东西)
//    看家lookHome方法（无参数）
//    2.定义猫类
//    属性：年龄，颜色
//    行为：eat(String something)方法(something表示吃的东西)
//    逮老鼠catchMouse方法（无参数）
//    3.定义Person饲养员类
//    属性：姓名，年龄
//    行为：饲养动物keepPet(Dog dog,String something)方法
//    要求：
//    1.Person的饲养动物的方法需要两个参数
//    第一个参数：表示饲养的动物，既能饲养猫又能饲养狗。第二个参数：是给动物喂的食物
//    2.在Person的keepPet方法中调用子类的特有功能
    person p=new person(18,"张三");
    dog d=new dog(10,"白色");
    p.keepPet(d,"骨头");
}
}