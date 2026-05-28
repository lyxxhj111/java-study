package com.itheima5;

public class teacher extends person {
    private String subject;

    public teacher() {
    }
    public teacher(String name, int age, String subject) {
        super(name, age);
        this.subject = subject;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public void teach(){
        System.out.println("教书教书");
    }
}
