/**
 * 将二维数组的行和列交换
 */
package J1_basis.array;

public class ZhuanZhi {
    public static void main(String[] args) {
        int a[][]={{91,25,8},{56,14,2},{47,3,67}};
        int i,j,t;
        for(i=0;i<3;i++)
            for(j=i+1;j<3;j++){
                t=a[i][j];
                a[i][j]=a[j][i];
                a[j][i]=t;
            }
        for(i=0;i<3;i++) {
            for (j = 0; j < 3; j++) {
                System.out.print(" "+a[i][j]);
            }
            System.out.print('\n');
        }
    }
}
