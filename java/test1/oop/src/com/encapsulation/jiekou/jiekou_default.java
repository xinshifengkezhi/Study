package com.encapsulation.jiekou;

public interface jiekou_default {
    void printa();

    default void moren(){
        System.out.println("TestDefault.moren");
        System.out.println("接口法");
    }

    public static void testStatic01(){
        System.out.println("hbadyubububhbjshbdfbusf");
    }
}

class ceshi01 implements jiekou_default{

    @Override
    public void printa() {


    }
    public static void testStatic01(){
        System.out.println("hbadyubububhbjshbdfbusf");
    }
}
