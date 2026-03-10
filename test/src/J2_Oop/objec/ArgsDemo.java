/**
 * 编写一个类，将main方法的所有运行参数输出到控制台，如果没有运行时参数则输出“无运行参数”提示
 */
package J2_Oop.objec;

public class ArgsDemo {
    public static void main(String[] args) {
        int lengh = args.length;
        if (lengh == 0) {
            System.out.println("无运行参数");
        } else {
            for (int i = 1; i <= args.length; i++) {
                System.out.println(i);
            }
        }
    }
}
