package J2_Oop.yaosu;

abstract class TrafficLight {
    protected abstract void Light();
}

class RedLight extends TrafficLight{
    protected void Light(){
        System.out.println("红灯亮45秒");
    }
}

class YellowLight extends TrafficLight{
    @Override
    protected void Light() {
        System.out.println("黄灯亮5秒");
    }
}

class GreenLight extends TrafficLight{
    @Override
    protected void Light() {
        System.out.println("绿灯亮30秒");
    }
}

class test4{
    public static void main(String[] args) {
        stk(new RedLight());
        stk(new YellowLight());
        stk(new GreenLight());
    }

    private static void stk(TrafficLight a){
        a.Light();
    }
}