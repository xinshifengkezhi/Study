/**
 * 输出宽为l的菱形
 */
package J1_basis.flow;

import java.util.Scanner;

public class Rhombus {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int l=sc.nextInt();
        int i,j;
        int n,t;
        t=l/2+1;
        for(i=1;i<=l;i++){
            n=Math.abs(t-i);
            for(j=1;j<=n;j++){
                System.out.print("   ");
            }
            for(j=1;j<=l-2*n;j++){
                System.out.print(" * ");
            }
            for(j=0;j<n;j++){
                System.out.print("   ");
            }
            System.out.print('\n');
        }
        sc.close();
    }
}
