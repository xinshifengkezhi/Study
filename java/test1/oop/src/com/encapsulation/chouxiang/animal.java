package com.encapsulation.chouxiang;

import com.mabo_java.Animal;

public abstract class animal {
    int age;
    public abstract void rest();
    public abstract void run();
    public void shout(){
        System.out.println("Animal.shout");
    }
}

class Dog extends Animal {
    public void rest(){
        System.out.println("Dog.rest");
    }

    public void run(){
        System.out.println("Dog.run");
    }
}
