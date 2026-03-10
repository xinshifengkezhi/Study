package J2_Oop.packageNEI;

public class People1 {

    Heart k1=new Heart();


    class Heart{
        protected void tiao(){
            System.out.println("心跳开始加速跳动");
            System.out.println("心跳越来越快了");
            System.out.println("恭喜你，你嗝屁了！");
        }
    }

    protected void walk(){
        System.out.println("你开始走路");
        k1.tiao();
    }

    public static void main(String[] args) {
        People1 p1=new People1();
        p1.walk();
    }
}
