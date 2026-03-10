package J2_Oop.objec;

import java.util.Scanner;

public class Card {
    int time;
    double money;

    public Card(int time,double money){
        this.time=time;
        this.money=money;
    }

    public void xiaoFei(){
        System.out.println("您有一笔大额消费，交易金额："+this.money);
        System.out.println("您最近有"+this.time+"笔交易");
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Card p=new Card(0,0);
        while(true){
            System.out.print("支付金额：");
            p.money=sc.nextDouble();
            p.time++;
            p.xiaoFei();
        }
    }
}
