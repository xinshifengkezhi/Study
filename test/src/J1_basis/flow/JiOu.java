/**
 * 判断一个数的奇偶性
 */
package J1_basis.flow;

import java.util.Scanner;

public class JiOu {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int x=sc.nextInt();
        if(x%2==1){
            System.out.println(x+"是奇数");
        }else{
            System.out.println(x+"是偶数");
        }
        sc.close();
    }
}
