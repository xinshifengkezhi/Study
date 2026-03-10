package J3_nucleus.ChangYongLei;

import java.util.Random;

public class Random1 {
    public static void main(String[] args) {
        Random r=new Random();
        int sum=0,a,count=0;
        while(count<=6){
            a=r.nextInt(30)+2;
            if(a%2==0){
                System.out.println(a);
                sum+=a;
                count++;
            }
        }
        System.out.println(sum);
    }
}
