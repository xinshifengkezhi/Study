package J3_nucleus.String;

public class Midom {

    static char mid(String a){
        int l=a.length();
        if(l%2==0){
            return a.charAt(l/2-1);
        }else {
            return a.charAt(l / 2);
        }
    }

    public static void main(String[] args) {
        String a="欢迎来到北京";
        String b="欢迎同学们来到北京";
        System.out.println(mid(a));
        System.out.println(mid(b));
    }
}
