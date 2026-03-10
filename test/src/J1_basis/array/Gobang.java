/**
 * 建立10*10的棋盘，实现五子棋小游戏
 */
package J1_basis.array;

import java.util.Arrays;
import java.util.Scanner;

public class Gobang {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean finish = false; // 设置结束与否的标记
        int turn = 1; // 标记作用，以此判断由谁来落子
        int x = 0, y = 0; // 定义坐标变量
        final char PLAYER1 = '*';// 定义玩家1的棋子
        final char PLAYER2 = 'o';// 定义玩家2的棋子
        final char EMPTY = '-';// 定义空的地方

        /* 填充棋盘为空区域 */
        char checkerboard[][] = new char[10][10];
        for (int i = 0; i < checkerboard.length; i++) {
            Arrays.fill(checkerboard[i], EMPTY);
        }

        game : while (!finish) {
            /* 输出棋盘当前的状态 */
            System.out.println("---------------------");
            System.out.println("  0 1 2 3 4 5 6 7 8 9");
            for (int i = 0; i < checkerboard.length; i++) {
                System.out.print(i + " ");
                for (int j = 0; j < checkerboard[i].length; j++) {
                    System.out.print(checkerboard[i][j] + " ");
                }
                System.out.println();
            }
            System.out.println("---------------------");

            /* 选择玩家执子 */
            System.out.println("输入坐标需只输入数字即可");
            if (turn == 1) {
                System.out.println("玩家一放置" + PLAYER1);
            } else {
                System.out.println("玩家二放置" + PLAYER2);
            }

            /* 输入棋盘落子坐标 */
            String str = sc.nextLine();
            /**
             * chatAt(i)方法用来将数组中下标为i的值转化为字符并输出；
             * String.valueOf()方法可以将字符类型转换为字符串类型
             * Integer.parseInt()方法可以将字符串类型转换为10进制整数类型
             */
            x = Integer.parseInt(String.valueOf(str.charAt(0)));
            y = Integer.parseInt(String.valueOf(str.charAt(1)));

            /* 判断是否超出棋盘范围 */
            if (x < 0 || x > 9 || y < 0 || y > 9) {
                System.out.println("超出棋盘放置范围，请重新选择坐标");
                continue;
            }

            /* 执行玩家落子的命令*/
            if (checkerboard[x][y] == EMPTY) {
                if (turn == 1) {
                    checkerboard[x][y] = PLAYER1;
                } else {
                    checkerboard[x][y] = PLAYER2;
                }
            } else {
                System.out.println("此处已经有子了，请重新选择落子坐标");
                continue;
            }

            /* 判断是否有五子连续连成一条直线的情况*/
            for (int i = 0; i < checkerboard.length; i++) {
                for (int j = 0; j < checkerboard[i].length; j++) {
                    char flagch = checkerboard[i][j];
                    if (flagch == EMPTY) {// 依次扫描棋盘寻找棋子
                        continue;//若为空则继续下一个坐标
                    }
                    /* 判断从下向上*/
                    if (j - 4 >= 0) {
                        if (checkerboard[i][j - 1] == flagch
                                && checkerboard[i][j - 2] == flagch
                                && checkerboard[i][j - 3] == flagch
                                && checkerboard[i][j - 4] == flagch) {
                            finish = true;
                            break game;
                        }
                    }

                    /* 判断从上向下 */
                    if (j + 4 <= 9) {
                        if (checkerboard[i][j + 1] == flagch
                                && checkerboard[i][j + 2] == flagch
                                && checkerboard[i][j + 3] == flagch
                                && checkerboard[i][j + 4] == flagch) {
                            finish = true;
                            break game;
                        }
                    }
                    /* 判断从右到左 */
                    if (i - 4 >= 0) {
                        if (checkerboard[i - 1][j] == flagch
                                && checkerboard[i - 2][j] == flagch
                                && checkerboard[i - 3][j] == flagch
                                && checkerboard[i - 4][j] == flagch) {
                            finish = true;
                            break game;
                        }
                    }
                    /* 判断从左到右 */
                    if (i + 4 <= 9) {
                        if (checkerboard[i + 1][j] == flagch
                                && checkerboard[i + 2][j] == flagch
                                && checkerboard[i + 3][j] == flagch
                                && checkerboard[i + 4][j] == flagch) {
                            finish = true;
                            break game;
                        }
                    }
                    /* 判断右下向左上 */
                    if (i - 4 >= 0 && j - 4 >= 0) {
                        if (checkerboard[i - 1][j - 1] == flagch
                                && checkerboard[i - 2][j - 2] == flagch
                                && checkerboard[i - 3][j - 3] == flagch
                                && checkerboard[i - 4][j - 4] == flagch) {
                            finish = true;
                            break game;
                        }
                    }
                    /* 判断左下向右上 */
                    if (i + 4 <= 9 && j - 4 >= 0) {
                        if (checkerboard[i + 1][j - 1] == flagch
                                && checkerboard[i + 2][j - 2] == flagch
                                && checkerboard[i + 3][j - 3] == flagch
                                && checkerboard[i + 4][j - 4] == flagch) {
                            finish = true;
                            break game;
                        }
                    }
                    /* 判断右上向左下 */
                    if (i - 4 >= 0 && j + 4 <= 9) {
                        if (checkerboard[i - 1][j + 1] == flagch
                                && checkerboard[i - 2][j + 2] == flagch
                                && checkerboard[i - 3][j + 3] == flagch
                                && checkerboard[i - 4][j + 4] == flagch) {
                            finish = true;
                            break game;
                        }
                    }
                    /* 判断左上向右下 */
                    if (i + 4 <= 9 && j + 4 <= 9) {
                        if (checkerboard[i + 1][j + 1] == flagch
                                && checkerboard[i + 2][j + 2] == flagch
                                && checkerboard[i + 3][j + 3] == flagch
                                && checkerboard[i + 4][j + 4] == flagch) {
                            finish = true;
                            break game;
                        }
                    }
                }
            }
            turn *= -1; // 标记循环相乘，以此来轮换两个角色
        }

        /* 游戏结束以再次输出棋盘情况 */
        System.out.println("---------------------");
        System.out.println("  0 1 2 3 4 5 6 7 8 9");
        for (int i = 0; i < checkerboard.length; i++) {
            System.out.print(i + " ");
            for (int j = 0; j < checkerboard[i].length; j++) {
                System.out.print(checkerboard[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println("---------------------");
        /* 判断谁输谁赢 */
        if (turn == 1) {
            System.out.println("玩家一赢啦");
        } else {
            System.out.println("玩家二赢啦");
        }
        sc.close();
    }
}
