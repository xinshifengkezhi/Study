import java.util.Scanner;
public class Fibonacci {
    public static void main(String[] args) {
        Scanner x=new Scanner(System.in);
        System.out.println("请输入你需要的斐波那契的个数：");
        int a=x.nextInt();
        int i;
        long fib;
        System.out.println("斐波那契数列：");
        for(i=0;i<a;i++) {
            long startTime=System.currentTimeMillis();
            fib = fbnq(i);
            long endTime=System.currentTimeMillis();
            System.out.print(fib+"\t");
            System.out.println(endTime-startTime+"\n");
        }
    }

    public static long fbnq(int n){
        long t;
        if(n!=1&&n!=0)
        {
        t=fbnq(n-1)+fbnq(n-2);
        }
        else t=1;
        return t;
    }
}
