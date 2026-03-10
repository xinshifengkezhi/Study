package com.shuzu;

import java.util.Arrays;

public class erwei {
    public static void main(String[] args) {
        int [][] a=new int [3][];
        a[0]=new int[2];
        a[1]=new int[4];
        a[2]=new int[3];

        a[0][0]=100;
        a[0][1]=200;

        int [][] b={{1,2,3},{4,5},{6,7,8,9,}};

        for(int i=0;i<3;i++) {
            System.out.println(Arrays.toString(b[i]));
        }

    }
}
