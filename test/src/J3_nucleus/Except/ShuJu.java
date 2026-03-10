package J3_nucleus.Except;

import java.util.Scanner;

public class ShuJu {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        try{
            int c=sc.nextInt();
        }catch(Exception e){
            System.out.println("输错数据了，请输入整数");
        }
    }
}
