package com.chengxu;

import java.awt.*;
public class GameObject {
    Image img;  //图片
    int x,y;    //位置坐标
    int speed;   //物品移动速度
    int width,height;    //物品高度和宽度

    public void drawMyself(Graphics g){
        g.drawImage(img,x,y,width,height,null);     //画自己
    }

    public Rectangle getRec(){
        return new Rectangle(x,y,width,height);     //返回矩形
    }

    public GameObject(){}

    public GameObject(Image img, int x, int y, int speed, int width, int height) {
        this.img = img;
        this.x = x;
        this.y = y;
        this.speed = speed;
        this.width = width;
        this.height = height;
    }

    public GameObject(Image img, int x, int y, int speed) {
        this(img,x,y);
        this.speed = speed;

    }

    public GameObject(Image img, int x, int y) {
        this(img);
        this.x = x;
        this.y = y;
    }

    public GameObject(Image img) {
        this.img = img;
        if(this.img!=null){
            this.width=img.getWidth(null);
            this.height=img.getHeight(null);
        }
    }
}
