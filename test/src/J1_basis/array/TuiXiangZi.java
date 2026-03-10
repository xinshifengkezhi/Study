/**
 * 编写一个简易的推箱子的游戏，使用10x8的二维字符数据表示游戏画面
 */
package J1_basis.array;

import com.sun.org.apache.bcel.internal.generic.GOTO;


import java.util.Scanner;

public class TuiXiangZi {
    public static void main(String[] args) {
        char q[][]=new char[8][10];
        int i,j,i1=0,j1=0,i2=0,j2=0;
        int dong;
        char t;
        boolean zs,zx,ys,yx,bell=false;
        for(i=0;i<8;i++){
            for(j=0;j<10;j++){
                q[i][j]=' ';
            }
        }
        for(i=0;i<10;i++) q[0][i]='H';
        for(i=0;i<10;i++) q[7][i]='H';
        for(i=0;i<7;i++) q[i][0]='H';
        for(i=0;i<7;i++) q[i][9]='H';
        q[1][3]='H';
        q[2][3]='H';
        q[3][3]='H';
        q[2][5]='H';
        q[3][5]='H';
        q[3][6]='H';
        q[5][4]='H';
        q[5][5]='H';
        q[5][6]='h';
        q[6][4]='H';
        q[3][8]='H';
        q[3][9]='H';
        q[1][4]='&';
        q[2][2]='o';
        q[6][5]='*';
        System.out.println("H表示墙壁，&表示玩家角色，");
        System.out.println("o表示箱子，*表示目的地。");
        System.out.print("按0开始游戏");
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        while(true) {
            /**
             * 输出画面
             */
            System.out.println("------------------------------");
            for (i = 0; i < 8; i++) {
                for (j = 0; j < 10; j++) {
                    System.out.print(" " + q[i][j] + " ");
                }
                System.out.print('\n');
            }
            System.out.println("------------------------------");
            System.out.println("4：左移，6：右移，8：上移；2：下移");
            System.out.println("enter：继续下一步");
            System.out.print(" 请选择你的移动方向：");
            for (i = 0; i < 8; i++) {
                for (j = 0; j < 10; j++) {
                    if (q[i][j] == '&') {
                        i1 = i;
                        j1 = j;
                    }
                    if (q[i][j] == 'o') {
                        i2 = i;
                        j2 = j;
                    }
                }
            }
            zs = (q[i2 - 1][j2] == 'H') && (q[i2][j2 - 1] == 'H');
            zx = (q[i2 + 1][j2] == 'H') && (q[i2][j2 - 1] == 'H');
            ys = (q[i2 - 1][j2] == 'H') && (q[i2][j2 + 1] == 'H');
            yx = (q[i2 + 1][j2] == 'H') && (q[i2][j2 + 1] == 'H');
            if (zs || zx || ys || yx) {
                System.out.println("没有出路啦，游戏结束");
                break;
            }
            /**
             * 判断方向
             */
               dong = sc.nextInt();
               if (dong == 8) {
                   if (q[i1 - 1][j1] == 'H') {
                       bell = true;
                   } else{
                       if (q[i1 - 1][j1] == 'o') {
                           if (q[i1 - 2][j1] == 'H') {
                               bell = true;
                           } else{
                               t = q[i1 - 1][j1];
                               q[i1 - 1][j1] = q[i1 - 2][j1];
                               q[i1 - 2][j1] = t;
                           }
                       }
                       if(!bell) {
                           t = q[i1][j1];
                           q[i1][j1] = q[i1 - 1][j1];
                           q[i1 - 1][j1] = t;
                       }
                   }
               }
               if (dong == 2) {
                   if (q[i1 + 1][j1] == 'H') {
                       bell = true;
                   } else{
                       if (q[i1 + 1][j1] == 'o') {
                           if (q[i1 + 2][j1] == 'H') {
                               bell = true;
                           } else{
                               t = q[i1 + 1][j1];
                               q[i1 + 1][j1] = q[i1 + 2][j1];
                               q[i1 + 2][j1] = t;
                           }
                       }
                       if(!bell) {
                           t = q[i1][j1];
                           q[i1][j1] = q[i1 + 1][j1];
                           q[i1 + 1][j1] = t;
                       }
                   }
               }
               if (dong == 6) {
                   if (q[i1][j1 + 1] == 'H') {
                       bell = true;
                   } else{
                       if (q[i1][j1 + 1] == 'o') {
                           if (q[i1][j1 + 2] == 'H') {
                               bell = true;
                           } else{
                               t = q[i1][j1 + 1];
                               q[i1][j1 + 1] = q[i1][j1 + 2];
                               q[i1][j1 + 2] = t;
                           }
                       }
                       if(!bell) {
                           t = q[i1][j1];
                           q[i1][j1] = q[i1][j1 + 1];
                           q[i1][j1 + 1] = t;
                       }
                   }
               }
               if (dong == 4) {
                   if (q[i1][j1 - 1] == 'H') {
                       bell = true;
                   } else{
                       if (q[i1][j1 - 1] == 'o') {
                           if (q[i1][j1 - 2] == 'H') {
                               bell = true;
                           } else{
                               t = q[i1][j1 - 1];
                               q[i1][j1 - 1] = q[i1][j1 - 2];
                               q[i1][j1 - 2] = t;
                           }
                       }
                       if(!bell) {
                           t = q[i1][j1];
                           q[i1][j1] = q[i1][j1 - 1];
                           q[i1][j1 - 1] = t;
                       }
                   }
               }
               if (bell) {
                   System.out.println("墙壁无法通过，请重新选择移动方向：");
                   bell=false;
               }//判断是否无法移动；
               if (q[6][7] == '*') {
                   q[6][7] = ' ';
                   for (i = 0; i < 8; i++) {
                       for (j = 0; j < 10; j++) {
                           System.out.print(" " + q[i][j] + " ");
                       }
                       System.out.print('\n');
                   }
                   System.out.println("恭喜通关");
                   break;
               }//判断是否通关；
        }
    }
}
