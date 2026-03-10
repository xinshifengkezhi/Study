package J3_nucleus.Except;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        try{
            int a=sc.nextInt();
            String k=sc.nextLine();
            int b=sc.nextInt();
            if(k=="+"){
                add1(a,b);
            }

            if(k=="+"){
                subtract(a,b);
            }

            if(k=="+"){
                multiplicat(a,b);
            }

            if(k=="+"){
                divse(a,b);
            }

        }catch(InputMismatchException e){
            System.out.println("请输入整数");
        }
    }

    private static void add1(int a,int b){
        int c;
        c=a+b;
        System.out.println(c);
    }

    private static void subtract(int a,int b){
        int c;
        c=a-b;
        System.out.println(c);
    }

    private static void multiplicat(int a,int b){
        int c;
        c=a*b;
        System.out.println(c);
    }

    private static void divse(int a,int b){
        int c;
        c=a/b;
        System.out.println(String.format("%.2f",c));
    }

}
