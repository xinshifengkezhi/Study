package J2_Oop.yaosu;

class Bird {}

class Chicken extends Bird{}

class test2{
    public static void main(String[] args) {
        Bird b=new Bird();
        Chicken c=new Chicken();
        if(c instanceof Bird){
            System.out.println("鸡是鸟，因为鸡是鸟的子类");
        }
    }
}
