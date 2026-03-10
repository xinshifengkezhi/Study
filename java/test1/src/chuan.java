public class chuan {
    public static void main(String[] args) {
        String s0=null;
        String s1="";
        String s2="java 12jdk";
        String s4="Java 12jdk";
        String s3=new String("java 12jdk");
        String s6="How are you";
        System.out.println(s1.length());

        System.out.println(s2.charAt(3));
        System.out.println(s2.length());
        System.out.println(s2.equals(s4));
        System.out.println(s2.equalsIgnoreCase(s4));
        System.out.println(s2.indexOf("12"));
        System.out.println(s2.indexOf("135"));
        String s=s2.replace("","@");
        System.out.println("result is :"+s);
        System.out.println(s2.charAt(4));

        System.out.println("========字符串测试=========");
        System.out.println(s6.startsWith("How"));
        System.out.println(s6.endsWith("you"));
        s=s6.substring(4);
        System.out.println(s);
        s=s6.substring(4,7);
        System.out.println(s);
        s=s6.toLowerCase();
        System.out.println(s);
        s=s6.toUpperCase();
        System.out.println(s);
        String s7="   How old are you???   ";
        s=s7.trim();
        System.out.println(s);
        System.out.println(s7);

    }
}
