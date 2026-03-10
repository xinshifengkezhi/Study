package J2_Oop.objec;

public class Kfc {
    int bing;
    public Kfc(int bing){
        this.bing=bing;
    }
    public Kfc(){
        this(0);
    }

    public static void main(String[] args) {
        Kfc pre1=new Kfc();
        System.out.println("商家默认不加冰，可乐里有"+pre1.bing+"块冰块");
        Kfc pre2=new Kfc(3);
        System.out.println("张三要求加3个冰块，可乐里有"+pre2.bing+"个冰块");
    }
}
