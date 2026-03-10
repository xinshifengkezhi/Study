/**
 * 计算细胞分裂数目
 */
package J1_basis.flow;

public class FenLie {
    public static void main(String[] args) {
        int sum=1,k=1,i;
        for(i=0;i<10;i++){
            k=k*2;
            sum=sum+k;
        }
        System.out.println("第十代菌落中细胞的数目："+sum);
    }
}
