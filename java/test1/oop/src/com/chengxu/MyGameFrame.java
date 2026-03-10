package com.chengxu;
import sun.awt.image.OffScreenImage;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.event.WindowEvent;
import java.awt.event.WindowAdapter;
import static com.chengxu.GameUtil.*;
public class MyGameFrame extends Frame{
    Image bgIme=GameUtil.getImage("F:\\sucai\\bg.png");
    Image planeImg=GameUtil.getImage("F:\\sucai\\plane.png");

    Plane plane=new Plane(planeImg,200,200,3);

    public void launchFrame(){

    }
    public void paint(Graphics g){
        g.drawImage(bgIme,0,0,FRAME_WIDTH,FRAME_HIGHT,null);
        plane.drawMyself(g);
    }

    public static void main(String[] args) {
        MyGameFrame beijing=new MyGameFrame();
        MyGameFrame plane=new MyGameFrame();

    }


}
