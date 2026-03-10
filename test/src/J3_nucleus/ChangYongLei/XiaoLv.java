package J3_nucleus.ChangYongLei;

public class XiaoLv {
    public static void main(String[] args) {
        String st6="";
        String st7="";
        double start , end;
        start=System.currentTimeMillis();
        for (int i = 0; i < 1000; i++) {
            st6+=i;
        }
        end=System.currentTimeMillis();
        System.out.println("+=运算符用时："+(end-start));

        start=System.currentTimeMillis();
        for (int i = 0; i <1000 ; i++) {
            String k=String.valueOf(i);
            st7=st7.concat(k);
        }
        end=System.currentTimeMillis();
        System.out.println("concat()方法用时："+(end-start));
    }
}
