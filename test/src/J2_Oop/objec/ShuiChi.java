package J2_Oop.objec;

import java.util.Scanner;

public class ShuiChi {
    double volume;
    public ShuiChi(double volume){
        this.volume=volume;
    }

    public void chou(){
        if(this.volume>=997){
            this.volume=1000;
            System.out.println("水池已经满啦");
        }else{
            this.volume+=3;
            System.out.println("水池里还有" + this.volume + "升水");
        }
    }

    public void fang(){
        if(this.volume<=2){
            this.volume=0;
            System.out.println("水池里已经没有水啦");
        }else {
            this.volume -= 2;
            System.out.println("水池里还有" + this.volume + "升水");
        }
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        ShuiChi s=new ShuiChi(0);
        while(true){
            System.out.println("0:放水，1:抽水，enter:确定");
            System.out.print("请选择抽水还是放水：");
            int k=sc.nextInt();
            if(k==1){
                s.chou();;
            }
            if(k==0){
                s.fang();;
            }
            if(k!=1&&k!=0){
                System.out.println("你别闹");
            }
        }
    }
}
