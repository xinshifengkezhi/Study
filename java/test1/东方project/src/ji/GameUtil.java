package ji;

import javax.imageio.ImageIO;
import java.awt.*;
import java.io.IOException;
import java.net.URL;

public class GameUtil {

    public static Image getImage(String path){
        URL url =GameUtil.class.getClassLoader().getResource(path);
        try {
            Image img=ImageIO.read(url);
        } catch (IOException e) {
            e.printStackTrace();

        }
        return null;
    }
}
