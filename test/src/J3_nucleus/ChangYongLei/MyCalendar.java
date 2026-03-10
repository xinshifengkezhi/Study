package J3_nucleus.ChangYongLei;

import java.util.Calendar;

public class MyCalendar {
    public static void main(String[] args) {
        StringBuilder str = new StringBuilder();
        Calendar c = Calendar.getInstance();
        int year = c.get(Calendar.YEAR);
        int month = c.get(Calendar.MONTH) + 1;
        c.add(Calendar.MONTH, 1);
        c.set(Calendar.DAY_OF_MONTH, 0);
        int dayCount = c.get(Calendar.DAY_OF_MONTH);
        c.set(Calendar.DAY_OF_MONTH, 1);
        int week = c.get(Calendar.DAY_OF_WEEK);
        int day = 1;
        str.append("\t\t" + year + "-" + month + "\n");
        str.append("日\t一\t二\t三\t四\t五\t六\n");
        for (int i = 1; i <= 7; i++) {
            if (i < week) {
                str.append("\t");
            } else {
                str.append(day + "\t");
                day++;
            }
        }
        str.append("\n");
        int i = 1;
        while (day <= dayCount) {
            str.append(day + "\t");
            if (i % 7 == 0) {
                str.append("\n");
            }
            i++;
            day++;
        }
        System.out.println(str);
    }
}
