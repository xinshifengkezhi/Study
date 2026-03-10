package com.mabo_java;

public class jicheng {
    public static void main(String[] args) {
        Student s1=new Student("马波",180,"机械设计制造及其自动化");
        System.out.println(s1 instanceof Student);
        System.out.println(s1 instanceof Preson);
        s1.study();
    }

}
class Preson{
    String name;
    int height;
    public void rest(){
        System.out.println("休息");
    }
}
class Student extends Preson{

    String zhuan;

    public void study(){
        System.out.println("学习");
        rest();
        System.out.println(this.zhuan);
    }

    public  Student(String name, int height,String zhuan){
        this.name=name;
        this.height=height;
        this.zhuan=zhuan;
    }
}
class Boy extends Preson {

}
