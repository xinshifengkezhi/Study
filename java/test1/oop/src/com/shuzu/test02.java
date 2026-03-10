package com.shuzu;

public class test02 {
    public static void main(String[] args) {
        int[] a={10,20,30,40};
        for(int sty:a){
            System.out.print(" "+sty);
        }
        int b []=new int [20];
        int c []=new int [20];
        int i;
        for(i=0;i<20;i++){
            b[i]=i*i;
            c[i]=i*i*i;
            System.out.print("\t"+b[i]+" "+c[i]);
        }
        System.arraycopy(b,3,c,5,10);
        System.out.println("\n");
        for(i=0;i<20;i++){
            System.out.print("\t"+b[i]+" "+c[i]);
        }

    }
}
