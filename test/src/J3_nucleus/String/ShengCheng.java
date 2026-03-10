package J3_nucleus.String;

public class ShengCheng {
    public static void main(String[] args) {
        StringBuilder sb=new StringBuilder("熊出没小心");
        sb=sb.insert(2,",");
        System.out.println(sb);

        StringBuilder stbr=new StringBuilder("13891271829");
        stbr=stbr.delete(3,7);
        stbr=stbr.insert(3,"****");
        System.out.println(stbr);

        String str1="1234567890987654321L";
        System.out.println(str1.length());
        System.out.println(str1.charAt(5));
    }

}
