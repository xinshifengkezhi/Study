package J3_nucleus.String;

import java.util.Scanner;

public class GeShiHua {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入四位字符串");
        String numbers = sc.next();
        String regex="(..)+(.){2,4}";

            boolean b = numbers.matches(regex);
            if (b) {
                System.out.println(numbers + "满足格式");
            } else {
                System.out.println(numbers + "不满足格式");
            }
        sc.close();
        }


}
