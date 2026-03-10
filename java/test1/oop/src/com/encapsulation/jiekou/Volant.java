package com.encapsulation.jiekou;

public interface Volant {
    int FLY_HIGHT=100;
    void fly();
}

interface Honest {
    void helpOther();
}
class GoodMan implements Honest{

    @Override
    public void helpOther() {
        System.out.println("扶老奶奶过马路！");
    }
}

class BirdMan implements  Honest{

    @Override
    public void helpOther() {
        System.out.println("我在飞！");
    }
}
class Angel implements Honest,Volant{

    @Override
    public void fly() {
        System.out.println("我在飞！");
    }

    @Override
    public void helpOther() {

    }
}
class Plane implements  Volant{

    @Override
    public void fly() {
        System.out.println("我在飞！");
    }
}