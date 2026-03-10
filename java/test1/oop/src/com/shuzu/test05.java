package com.shuzu;

import org.omg.CORBA.ARG_OUT;

import java.sql.SQLOutput;
import  java.util.Arrays;
public class test05 {
    public static void main(String[] args) {
        int []a={1,2,5,8,33,45,75,72,40};
        System.out.println(a);
        System.out.println(Arrays.toString(a));
        Arrays.sort(a);
        System.out.println(Arrays.toString(a));
        System.out.println(Arrays.binarySearch(a,12));
        System.out.println(Arrays.binarySearch(a,8));
        Arrays.fill(a,2,5,30);
        System.out.println(Arrays.toString(a));
    }

}
