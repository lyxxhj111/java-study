package com.itheima.static2;

public class test {
    public static void main(String[] args) {
        student s1=new student();
        s1.name="肖惠惠";
        s1.age=18;
        student.teacher="小王";

        student s2= new student();
        s2.name="李雄";
        s2.age=19;
        student.teacher="小李";

        System.out.println(s2.name+" "+s2.age+" "+student.teacher);
    }
}
