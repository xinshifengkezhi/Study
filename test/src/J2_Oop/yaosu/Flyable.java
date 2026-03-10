package J2_Oop.yaosu;

public interface Flyable {
    void fly();
}

abstract class Insect{
     protected int legs;

     abstract void reproduce();
}

class House extends Insect implements Flyable{

    public House(int legs) {
        this.legs = legs;
    }
    @Override
    void reproduce() {
        System.out.println("苍蝇的繁殖方式是产卵");
    }

    @Override
    public void fly() {
        System.out.println("苍蝇可以在空中飞行");
    }
}

class Test01{
    public static void main(String[] args) {
        House h1=new House(6);
        System.out.println("苍蝇有"+h1.legs+"条腿");
        h1.fly();
        h1.reproduce();
    }
}
