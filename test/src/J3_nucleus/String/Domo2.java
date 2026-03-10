package J3_nucleus.String;

import java.util.Scanner;

public class Domo2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String a=sc.nextLine();
        int length=a.length();
        char k[]=a.toCharArray();
        char n[]=new char[length];
        for(int i=0;i<length;i++){
            n[i]=k[length-i-1];
        }
        String b=new String(n);
        System.out.println(b);
        sc.close();
    }
}
