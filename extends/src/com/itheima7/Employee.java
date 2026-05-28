package com.itheima7;

public class Employee {
    private String number;
    private String name;

//    构造方法


    public Employee() {
    }

    public Employee(String number, String name) {
        this.number = number;
        this.name = name;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
    public void work(){
        System.out.println("员工"+name+"正在工作");
    }
}
