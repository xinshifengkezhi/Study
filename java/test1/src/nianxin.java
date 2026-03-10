import java.util.Scanner;
public class nianxin {
    public static void main(String[] nian){
        Scanner s=new Scanner(System.in);
        System.out.println("*************薪水计算器*************");
        while(true)
        {
            System.out.println("请输入月薪：");
            int monthSalary=s.nextInt();
            System.out.println("请输入一年有几个月薪资：");
            int months=s.nextInt();
            int yearSalary=monthSalary*months;
            System.out.println("你的年薪为："+yearSalary);
            if(yearSalary>=200000)
            {
                System.out.println("恭喜你超过全国98%的人");
            }else if(yearSalary>=100000)
            {
                System.out.println("恭喜你超过全国90%的人");
            }
            else System.out.println("继续加油吧，未来的路还很长");
            int comm=s.nextInt();
            if(comm==0)break;
            else if(comm==1)continue;
        }
    }
}

