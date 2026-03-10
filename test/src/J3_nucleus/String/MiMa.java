package J3_nucleus.String;

import java.util.Scanner;

public class MiMa {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("请输入8-20位密码，要求至少包含大小写字母，数字中的两种");
        String mima=sc.nextLine();
        if(heGe(mima)){
            System.out.println("此密码符合要求");
        }else{
            System.out.println("请按要求重新输入密码");
        }
    }

    static boolean heGe(String a){
        if(!a.matches("[a-zA-z0-9]{8,20}")){
            return false;
        }
        int count=0;
        if(a.matches(".*[a-z].*")){
            count++;
        }
        if(a.matches(".*[A-Z].*")){
            count++;
        }
        if(a.matches(".*[0-9].*")){
            count++;
        }
        if(count<2){
            System.out.println("至少包含小写字母，大写字母或数字中的两种");
            return false;
        }else{
            return true;
        }
    }
}
