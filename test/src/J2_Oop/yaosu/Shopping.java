package J2_Oop.yaosu;

import java.util.Scanner;

public class Shopping {
    private int count;
    private final double jia=580;
    private double pe;


    private void pay(){
        System.out.println("您应支付"+jia+"元");
    }

    private void pay(int a){
        pe=a*jia*0.8;
        System.out.println("两件或两件以上享受八折优惠");
        System.out.println("您应支付"+pe+"元");
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Shopping p1=new Shopping();
        System.out.println("请输入购买数量：");
        p1.count=sc.nextInt();
        if(p1.count==1){
            p1.pay();
        }else{
            p1.pay(p1.count);
        }

    }
}
