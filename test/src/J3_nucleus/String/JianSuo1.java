package J3_nucleus.String;

import java.util.Scanner;

public class JianSuo1 {
    public static void main(String[] args) {
        String shaff[][]=new String[2][];
        shaff[0]=new String[]{"《明史讲义》","《明代社会生活史》","《紫禁城的黄昏》","《中国的黄金时代》",
                        "《国史十六讲》","《停滞的帝国》", "《唐朝定居指南》","《明史简述》",
                        "《明史十讲》","《大明风物志》","《西方眼中的中国》","《皇帝与秀才》"};
        shaff[1]=new String[]{"《Java》","《JavaWeb》","《C语言》","《C++》","《Linux C》",
                        "《论语》","《资治通鉴》","《四十二章经》","《史记》","《隋唐史》"};
        int i,j,l=shaff.length;
        int length[]=new int[shaff.length];
        for(j=0;j<l;j++){
            length[j]=shaff[j].length;
        }
        Scanner sc=new Scanner(System.in);
        System.out.println("请输入您要搜索的书籍：");
        String guan=sc.nextLine();
        int count=0;
        System.out.println("-------------搜索结果--------------");
        for(j=0;j<l;j++)
            for(i=0;i<length[j];i++){
                if(shaff[j][i].indexOf(guan)!=-1){
                    System.out.println(shaff[j][i]+"：放在第"+(j+1)+"个书柜里的"+(i+1)+"号位置上");
                    count++;
                }
            }
        if(count==0){
            System.out.println("抱歉，没有找到你想要的书籍");
        }
    }
}
