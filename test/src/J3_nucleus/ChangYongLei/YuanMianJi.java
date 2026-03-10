package J3_nucleus.ChangYongLei;

import java.util.Scanner;

public class YuanMianJi {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("请输入园的半径：");
        double r=sc.nextDouble();
        double sqr=r*r*Math.PI;
        System.out.println("该圆的面积是："+String.format("%.5f",sqr));
    }
}
