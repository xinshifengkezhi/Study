package J3_nucleus.ChangYongLei;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Gai {
    public static void main(String[] args) {
        String str="现在是2021年08月08日13点20分05秒";
        SimpleDateFormat stm=new SimpleDateFormat("现在是yyyy年MM月dd日HH点mm分ss秒");
        Date date=null;
        try {
            date=stm.parse(str);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        SimpleDateFormat stt=new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
        System.out.println(stt.format(date));
    }
}
