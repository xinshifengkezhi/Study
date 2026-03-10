package com;
import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
public class shiyan extends JFrame {

    boolean left,up,right,down;
    boolean live=true;
    int x=250,y=400;
    static BufferedImage image1=null;
    static BufferedImage image2=null;
    static File file=null;
    public static void main(String[] args) {
        File a1=new File("F:\\sucai\\bg.png");
        File a2=new File("F:\\sucai\\plane.png");
        try {
            image1=ImageIO.read(a1);
        } catch (IOException e) {
            e.printStackTrace();
        }
        try {
        image2=ImageIO.read(a2);
        } catch (IOException e) {
            e.printStackTrace();
        }
        shiyan f1=new shiyan();
        f1.delay();

    }

    class KeyMonitor extends KeyAdapter {
        //按下
        @Override
        public void keyPressed(KeyEvent e) {
            addDirection(e);
        }
        //抬起
        @Override
        public void keyReleased(KeyEvent e) {
            minusDirection(e);
        }
    }

    public void delay(){
        setSize(500,500);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void paint(Graphics g){
        super.paint(g);
        g.drawImage(image1,0,0,500,500,null);
        g.drawImage(image2,x,y,30,48,null);
        //启动键盘监听
        this.addKeyListener(new KeyMonitor());

        if(left){
            x-=3;
        }
        if(right){
            x+=3;
        }
        if(up){
            y-=3;
        }
        if(down){
            y+=3;
        }
    }

    public void addDirection(KeyEvent e){
        switch (e.getKeyCode()){
            case KeyEvent.VK_LEFT:
                left=true;
                break;
            case KeyEvent.VK_RIGHT:
                right=true;
                break;
            case KeyEvent.VK_UP:
                up=true;
                break;
            case KeyEvent.VK_DOWN:
                down=true;
                break;
                default:break;
        }
    }

    public void minusDirection(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_LEFT:
                left = false;
                break;
            case KeyEvent.VK_RIGHT:
                right = false;
                break;
            case KeyEvent.VK_UP:
                up = false;
                break;
            case KeyEvent.VK_DOWN:
                down = false;
                break;
            default:
                break;
        }
    }



}

