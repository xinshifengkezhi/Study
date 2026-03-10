package J3_nucleus.Except;

import java.util.Scanner;

public class DingJia {
    final double ding=3.98;
    double kk;

    private static void chao (double n,double l) throws XianGou {
        if(n>1500){
            throw new XianGou(n);
        }else{
            System.out.println(String.format("%.2f",n*l));
        }
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        DingJia p3=new DingJia();
        System.out.println("请输入购买数量：");
        p3.kk=sc.nextDouble();
        try {
            chao(p3.kk,p3.ding);
        } catch (XianGou xianGou) {
            System.out.println(xianGou);
        }
    }
}

class XianGou extends Exception{
    private double ajin;

    public XianGou(double ajin) {
        this.ajin = ajin;
    }

    @Override
    public String toString() {
        return "限购1500克，您已超出";
    }
}
