/**
 * 输出连续的英文字母
 * 使用char型声明'a'~'g'.然后输出它们相加后的结果。
 */
package J1_basis.basis;

public class Zimu {
    public static void main(String[] args) {
        char cha[]=new char[]{'a','b','c','d','e','f','g'};
        int a=0,i;
        for(i=0;i<7;i++){
            a+=cha[i];
        }
        System.out.println(a);
    }
}
