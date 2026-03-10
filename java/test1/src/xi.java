import java.util.Scanner;
public class xi {
    public static void main(String[] kxy) {
       int a=10000,b=10,c,d,sum=0,i,j;
       for(i=0;i<=a;i++)
       {
           sum=he(i);
           if(sum==i)
               System.out.println(i);
           sum=0;
       }
    }
    public static int he(int k){
        int j,c,d,b,L=0;
        b=10;
        d=k;
        for(j=0;;j++)
        {
            c=d%b;
            L=L+c*c*c*c;
            d/=b;
            if(d==0)break;
        }
        return L;
    }
}