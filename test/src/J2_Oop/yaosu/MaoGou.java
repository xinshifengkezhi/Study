package J2_Oop.yaosu;

public class MaoGou {

    public boolean equals(Object obj){
        return true;
    }
    public static void main(String[] args) {
        MaoGou mao =new MaoGou();
        MaoGou gou =new MaoGou();
        System.out.println("猫和狗是否为同类："+mao.equals(gou));
    }
}
