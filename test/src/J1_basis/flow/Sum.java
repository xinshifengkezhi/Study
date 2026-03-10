/**
 * 计算1~n的阶乘的倒数之和，用while循环语句。
 */
package J1_basis.flow;

import java.util.Scanner;

public class Sum {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int i=1,k;
        double sum=0,j=1;
        while(i<=n){
            k=i;
            while(k>0){
                j=j*k;
                k--;
            }
            sum=sum+1.0/j;
            j=1;
            i++;
        }
        System.out.println(String.format("%.2f",sum));
        sc.close();
    }
}
