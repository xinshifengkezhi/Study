package com.mabo_java;

public class zuhe {
    public static void main(String[] args) {

    }
}
class Preson2{
    String name;
    int height;
    public void rest(){
        System.out.println("休息");
    }
}
class Student2 /*extends Preson2*/{
    Preson2 person2=new Preson2();

    String zhuan;

    public void study(){
        System.out.println("学习");
        person2.rest();
        System.out.println(this.person2.name);
    }

    public  Student2(String name, int height,String zhuan){
        this.person2.name=name;
        this.person2.height=height;
        this.zhuan=zhuan;
    }
}