package J3_nucleus.String;

import java.util.Scanner;

public class QQnumber {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("请输入qq邮箱地址：");
        String qq=sc.nextLine();
        int i= qq.indexOf("@");
        if(i==-1){
            System.out.println("请输入正确的qq邮箱地址");
        }else{
            System.out.println(qq.substring(0,i));
        }
    }
}
