/**
 * 向张三卡号为1234567890987654321的银行卡里汇款10000元，控制台输出汇款单
 */
package J1_basis.basis;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class Composite3_2 {
    public static void main(String[] args) {
        Scanner x=new Scanner(System.in);
        System.out.print("请输入卡号：");
        long num=x.nextLong();
        System.out.print("请输入汇款金额：");
        double RMB=x.nextDouble();
        SimpleDateFormat df=new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        System.out.println('\t'+"中国工商银行");
        System.out.println("-------------------------");
        System.out.println("日期："+df.format(new Date()));
        System.out.println("户名：张三");
        System.out.println("账号："+num);
        System.out.println("币种：RMB");
        System.out.println("存款金额："+RMB);
        System.out.println("存款序号：010");
        System.out.println("柜员号：12345");
        System.out.println("-------------------------");
    }
}
