package com.itheima3;

public class person {
    private String name;
    private int age;

    public person() {
    }

    public person(int age, String name) {
        this.age = age;
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
    //    3.定义Person饲养员类
//    属性：姓名，年龄
//    行为：饲养动物keepPet(Dog dog,String something)方法
//    要求：
//    1.Person的饲养动物的方法需要两个参数
//    第一个参数：表示饲养的动物，既能饲养猫又能饲养狗。第二个参数：是给动物喂的食物
//    2.在Person的keepPet方法中调用子类的特有功能
    public void keepPet(animal pet,String something){
    pet.eat(something);
    if(pet instanceof dog){
        dog d=(dog)pet;
        d.lookHome();
    }else if(pet instanceof cat){
        cat c=(cat)pet;
        c.catchMouse();
    }
    }






}
