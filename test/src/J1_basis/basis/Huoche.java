/**
 * 计算载货区可以放置的箱子数
 */
package J1_basis.basis;

public class Huoche {
    public static void main(String[] args) {
        double wide=2;
        double length=4;
        double w=1.5;
        double l=1.5;
        int a,b,num;
        a=(int)(wide/w);
        b=(int)(length/l);
        num=a*b;
        System.out.println("载货区一层可以放"+num+"个箱子");

    }
}
