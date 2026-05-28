package com.itheima1;

import java.sql.SQLOutput;

public class outer {
    String name;

    public class Inner{
        final int a=10;
    }

    public Inner getInner(){
    return new Inner();
    }

}
