package J3_nucleus.Except;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Final {
    public static void main(String[] args) {
        try{
            Scanner sc=new Scanner(System.in);
            int a=sc.nextInt();
        }catch(InputMismatchException e){
            System.out.println("请输入整数");
        }finally{
            System.out.println("xx傻逼银行");
        }
    }
}
