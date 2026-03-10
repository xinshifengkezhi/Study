package com.chengxu;

import javax.imageio.ImageIO;
import java.awt.*;
import java.io.IOException;
import java.net.URL;


public class GameUtil {
    public static final int FRAME_WIDTH=500;
    public static final int FRAME_HIGHT=500;

    private GameUtil(){ }

    public static Image getImage(String path) {
        Image img = null;
        URL url = GameUtil.class.getClassLoader().getResource(path);
        try {
            Thread.sleep(40);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return null;
    }


}
