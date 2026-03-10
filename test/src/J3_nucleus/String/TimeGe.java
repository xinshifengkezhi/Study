package J3_nucleus.String;

import java.text.SimpleDateFormat;
import java.util.Date;

public class TimeGe {
    public static void main(String[] args) {
        Date date= new Date();
        String hour=String.format("%tI",date);
        String min=String.format("%tM",date);
        String s=String.format("%tS",date);
        System.out.println("当前时间为"+hour+":"+min+':'+s+"PM");
        System.out.printf("%tr%n", date);

        SimpleDateFormat sdf=new SimpleDateFormat("HH:MM:SS");
        Date al=new Date();
        String b=sdf.format(al);
        System.out.println(b);

    }
}
