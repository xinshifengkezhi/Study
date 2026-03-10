package com.mabo_java;

public class duotai {
    public static void main(String[] args) {
        animalCry(new Dog());
        animalCry(new Cat());

        Animal animal=new Dog();
        animal.shout();
        Dog d=(Dog)animal;
        d.seeDoor();
    }

    static  void animalCry(Animal a){
        a.shout();
    }
}
