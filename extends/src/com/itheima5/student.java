package com.itheima5;

public class student extends person{
    private String nianji;

    public student() {
    }

    public student(String name, int age, String nianji) {
        super(name, age);
        this.nianji = nianji;
    }

    public String getNianji() {
        return nianji;
    }

    public void setNianji(String nianji) {
        this.nianji = nianji;
    }

    public void study(){
        System.out.println("学习学习学习");
    }
    }



