package com.encapsulation.jiekou;

public class testMotal {
    public static void main(String[] args) {
        C c=new Cimpl01();
        c.testC();
    }
}
interface A{
    void testA();
}
interface B{
    void testB();
}
interface C extends A,B{
    void testC();
}
class Cimpl01 implements C{

    @Override
    public void testA() {
        System.out.println("abc");
    }

    @Override
    public void testB() {
        System.out.println("abc");
    }

    @Override
    public void testC() {
        System.out.println("abc");
    }
}

