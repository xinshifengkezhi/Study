package J3_nucleus.Except;

import java.util.Scanner;

public class Computer {

    static int gongYueShu(int a,int b) throws FuZhengShu {
        if(a<0||b<0){
            throw new FuZhengShu(a,b);
        }else{
            int i=a;
            while(true){
                if(b%i==0&&a%i==0){
                    return i;
                }
                i--;
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("请输入正整数来求它们的公约数：");
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c;
        try {
            c=gongYueShu(a,b);
            System.out.println(c);
        } catch (FuZhengShu fuZhengShu) {
            System.out.println(fuZhengShu);
        }

    }

}

class FuZhengShu extends Exception{
    int a,b;

    public FuZhengShu(int a,int b) {
        this.a = a;
        this.b=b;
    }

    @Override
    public String toString() {
        return "请输入正整数";
    }
}