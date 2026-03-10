package com.shuzu;

import java.util.Arrays;

public class paixu2 {
    public static void main(String[] args) {
        int a[]={3,8,5,9,4,2,1,7,6,0};
        int t,i,j;
        boolean biaoji;
        long startTime=System.currentTimeMillis();
        for(i=0;i<10;i++){
            biaoji=true;
            for(j=0;j<10-i-1;j++){
                if(a[j]>a[j+1]){
                    t=a[j];
                    a[j]=a[j+1];
                    a[j+1]=t;
                    biaoji=false;
                }
            }
            if(biaoji) break;
        }
        long endTime=System.currentTimeMillis();
        System.out.println(Arrays.toString(a));
        System.out.println(endTime-startTime);
    }
}
