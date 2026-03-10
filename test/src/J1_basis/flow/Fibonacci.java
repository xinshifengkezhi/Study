/**
 * 输出斐波那契数列的第n个数
 */
package J1_basis.flow;

import java.util.Scanner;

public class Fibonacci {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        int i;
        arr[0]=1;
        arr[1]=1;
        for(i=2;i<n;i++){
            arr[i]=arr[i-1]+arr[i-2];
        }
        System.out.println("该数组第"+n+"个数的值是："+arr[n-1]);
        sc.close();
    }
}
