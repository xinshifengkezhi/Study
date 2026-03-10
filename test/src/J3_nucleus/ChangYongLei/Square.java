package J3_nucleus.ChangYongLei;

import java.util.Scanner;

public class Square {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int length=sc.nextInt();
        int i,j;
        for (i=0;i<length;i++) {
            for(j=0;j<length;j++){
                System.out.print(" * ");
            }
            System.out.println();
        }
        sc.close();
    }
}
