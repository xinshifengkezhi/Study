package com.mabo_java;

public class super01 {
    public static void main(String[] args) {
        new ChildClass().f();
    }

}
class Father{
    public int value;
    public void f(){
        value=100;
        System.out.println("FatherClass.value"+value);
    }
}
class ChildClass extends Father{
    public int value;
    public int age;
    public void f(){
        super.f();
        value=200;
        System.out.println("FatherClass.value"+value);
        System.out.println(value);
        System.out.println(super.value);
    }
    public void f2(){
        System.out.println(age);
    }
}

