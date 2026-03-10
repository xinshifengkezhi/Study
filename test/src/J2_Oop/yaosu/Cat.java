package J2_Oop.yaosu;

import javax.sound.midi.Soundbank;
import java.awt.*;

public class Cat {
    private String name;
    private int age;
    private double weigth;
    private Color color;

    public Cat(String name, int age, double weigth, Color color) {
        this.name = name;
        this.age = age;
        this.weigth = weigth;
        this.color=color;
    }

    @Override
    public String toString() {

        return "名字："+name+'\n'+
                "年龄："+age+'\n'+
                "重量："+weigth+'\n'+
                "颜色："+color+'\n';
    }

    public static void main(String[] args) {
        Cat c1=new Cat("Java",12, 21.0,Color.black);
        Cat c2=new Cat("C++",12, 21.0,Color.white);
        Cat c3=new Cat("Java",12, 21.0,Color.black);
        System.out.println(c1);
        System.out.println(c2);
        System.out.println(c3);
    }
}
