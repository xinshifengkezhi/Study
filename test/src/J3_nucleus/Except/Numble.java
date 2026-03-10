package J3_nucleus.Except;

public class Numble {
    private static int count(int a,int b)throws Exception{
        return a*b;
    }

    public static void main(String[] args) {
        try {
            int c=count(123156623,57876876);
            System.out.println(c);
        } catch (Exception e) {
            System.out.println("超出int定义范围了");
        }
    }
}
