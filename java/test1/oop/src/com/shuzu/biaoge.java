package com.shuzu;

import java.util.Arrays;

public class biaoge {
    public static void main(String[] args) {
        Object[] a1={1001,"马波",19,"机械","1-28"};
        Object[] a2={1001,"马波",19,"机械","1-28"};
        Object[] a3={1001,"马波",19,"机械","1-28"};

        Object[][] epu=new Object[3][];
        epu[0]=a1;
        epu[1]=a2;
        epu[2]=a3;
        System.out.println(Arrays.toString(epu[0]));
    }
}
