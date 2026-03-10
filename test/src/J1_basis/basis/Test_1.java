/**
 * 统计圆柱形粮仓的粮食
 */
package J1_basis.basis;

import java.util.Scanner;

public class Test_1 {
    public static void main(String[] args) {
        final int TUN=270;
        final double PI=3.14;
        Scanner scanner=new Scanner(System.in);
        System.out.print("输入圆柱底面的直径：");
        int d=scanner.nextInt();
        System.out.print("\n");
        System.out.print("输入圆柱的高：");
        int h=scanner.nextInt();
        double r,v,k;
        d=10;
        h=3;
        r=d/2;
        v=r*r*PI*h;
        k=v*TUN;
        System.out.println("该粮仓可以存储"+k+"千克粮食");
    }
}
