/**
 * 打印出杨辉三角
 */
package J1_basis.array;

import java.util.Scanner;

public class YangHui {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int h=sc.nextInt();
        int yh[][]=new int[h][h];
        int i,j;
        yh[0][0]=1;
        for(i=1;i<h;i++){
            yh[i][0]=1;
            for (j=1;j<i;j++){
                yh[i][j]=yh[i-1][j-1]+yh[i-1][j];
            }
            yh[i][j]=1;
        }
        for(i=0;i<h;i++) {
            for (j = 0; j < i + 1; j++) {
                System.out.print(" "+yh[i][j]);
            }
            System.out.print('\n');
        }
    }
}
