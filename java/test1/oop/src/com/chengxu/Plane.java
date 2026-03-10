package com.chengxu;

import java.awt.*;

public class Plane extends GameObject {

    @Override
    public void drawMyself(Graphics g){
        super.drawMyself(g);

    }

    public Plane(Image img, int x, int y, int speed) {
        super(img, x, y, speed);
        x+=speed;
    }
}
