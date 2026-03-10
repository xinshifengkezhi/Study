import java.util.Scanner;
public class shui {
    public static void main(String[] args) {
        Scanner x=new Scanner(System.in);
        while(true)
        {
            int i,j;
            double shui=0,jin,k;
            System.out.println("请输入你的月薪");
            int monthSalary=x.nextInt();
            if(monthSalary<=3000) i=1;
            else if(monthSalary<=12000) i=2;
            else if(monthSalary<=25000) i=3;
            else if(monthSalary<=35000) i=4;
            else if(monthSalary<=55000) i=5;
            else if(monthSalary<80000) i=6;
            else i=7;
            k=monthSalary;
            switch(i)
            {
                case 7:shui=shui+(monthSalary-80000)*0.45-15160;monthSalary=80000;
                case 6:shui=shui+(monthSalary-55000)*0.35-7160;monthSalary=55000;
                case 5:shui=shui+(monthSalary-35000)*0.3-4410;monthSalary=35000;
                case 4:shui=shui+(monthSalary-25000)*0.25-2660;monthSalary=25000;
                case 3:shui=shui+(monthSalary-12000)*0.2-1410;monthSalary=12000;
                case 2:shui=shui+(monthSalary-3000)*0.1-210;monthSalary=3000;
                case 1:shui=shui+(monthSalary-0)*0.25-0;monthSalary=0;
            }
            jin=k-shui;
            System.out.println("你需要缴纳的税："+shui);
            System.out.println("你剩下的工资："+jin);
            j=x.nextInt();
            if(j==1)continue;
            if(j==0)break;
        }
    }
}
