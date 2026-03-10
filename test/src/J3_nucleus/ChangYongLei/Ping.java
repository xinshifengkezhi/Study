package J3_nucleus.ChangYongLei;

public class Ping {
    public static void main(String[] args) {
        Integer int1=new Integer("351");
        System.out.println("平方是："+int1*int1);

        String str3="JDK 11.0.1";
        char cr[]=str3.toCharArray();
        for(char c:cr){
            System.out.print("字符"+c);
            if(Character.isLetter(c)){
                System.out.println("是字母");
            }else if(Character.isDigit(c)){
                System.out.println("是数字");
            }else{
                System.out.println("既不是字母也不是数字");
            }
        }
    }
}
