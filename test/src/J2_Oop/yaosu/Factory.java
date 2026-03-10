package J2_Oop.yaosu;

abstract class Factory {
    abstract void manufacture();
}

class CarFactory extends Factory{
    @Override
    void manufacture() {
        System.out.println("汽车厂生产汽车");
    }
}

class ShoeFactory extends Factory{
    @Override
    void manufacture() {
        System.out.println("鞋厂生产鞋");
    }
}
