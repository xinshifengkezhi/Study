/**
 * 使用克莱姆法则求解二元一次方程组
 */
package J1_basis.basis;

public class Cramer {
    public static void main(String[] args) {
        /**
         * 21.8x+2y=28
         * 7x+8y=62
         */
        double x,y,a,b,c,d,e,f;
        a=21.8;
        b=2;
        c=7;
        d=8;
        e=28;
        f=62;
        x=(e*d-b*f)/(a*d-b*c);
        y=(a*f-e*c)/(a*d-b*c);
        System.out.println("x="+String.format("%.2f",x));
        System.out.println("y="+String.format("%.2f",y));
        boolean i,j,k;
        i=(a*x+b*y==e);
        j=(c*x+d*y==f);
        k=i&&j;
        System.out.println(k);
    }
}
