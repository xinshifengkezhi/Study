package com.encapsulation.jiekou;

public class test {
    public static void main(String[] args) {
        Angel a=new Angel();
        a.fly();
        a.helpOther();
        System.out.println(Volant.FLY_HIGHT);

        Volant a2=new Angel();
        a2.fly();

        jiekou_default c2=new ceshi01() ;
        c2.printa();
        c2.moren();
        System.out.println("==========静态方法=========");
        ceshi01.testStatic01();

    }
}
