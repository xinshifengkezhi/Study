package J2_Oop.yaosu;

abstract class Restaurant {
    abstract void order();

    public static void main(String[] args) {
        ksk(new Teacher01());
        ksk(new Student01());
        ksk(new Docter01());
    }

    private static void ksk(Restaurant a){
        a.order();
    }
}

class Teacher01 extends Restaurant{
    @Override
    void order() {
        System.out.println("老师写了“香辣肉丝”");
    }
}

class Student01 extends Restaurant{
    @Override
    void order() {
        System.out.println("学生点了“火腿炒面”");
    }
}

class Docter01 extends Restaurant{
    @Override
    void order() {
        System.out.println("医生点了“麻辣香锅”");
    }
}