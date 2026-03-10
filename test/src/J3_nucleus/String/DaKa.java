package J3_nucleus.String;

import java.util.Scanner;

public class DaKa {
    public static void main(String[] args) {
        String str[]={"张三","李四","王五","赵六","周七",
                "王哲","白浩","贾蓉","慕容阿三","黄蓉"};

        Scanner sc=new Scanner(System.in);
        System.out.println("请输入名字：");
        int i;
        boolean biaoJi=false;
        String stk=sc.nextLine();
        for(i=0;i<10;i++){
            if(stk.equals(str[i])){
                biaoJi=true;
            }
        }
        if(biaoJi){
            System.out.println("签到成功");
        }else{
            System.out.println("该员工不在该公司");
        }
    }
}
