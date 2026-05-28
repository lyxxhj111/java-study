package com.itheima6;

public class test {
    public static void main(String[] args) {
//        1.经理
//        成员变量：工号，姓名，工资，管理奖金
//        成员方法：工作（管理其他人），吃饭（吃米饭）
//        2.厨师
//        成员变量：工号，姓名，工资
//        成员方法：工作（炒菜），吃饭（吃米饭）
        manager a1=new manager("1001","小王",5000,500);
        System.out.println("工号为："+a1.getNumber()+" 姓名为："+a1.getName()+" 工资为："+a1.getMoney()+" 管理奖金"+a1.getPrice());
        a1.work();
        a1.eat();
        chef a2=new chef("1002","小王",5000);
        System.out.println("工号为："+a2.getNumber()+" 姓名为："+a2.getName()+" 工资为："+a2.getMoney());
        a2.work();
        a2.eat();
    }
}
