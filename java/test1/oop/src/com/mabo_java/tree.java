package com.mabo_java;

public class tree {
    public static void main(String[] args) {
        System.out.println("开始创建child对象");
        new ChildClass2();
    }
}
class Fatherclass2 {
    public Fatherclass2(){
        System.out.println("创建父类");
    }
}
class ChildClass2 extends Fatherclass2{
    public ChildClass2(){
        System.out.println("创建子类");
    }
}
