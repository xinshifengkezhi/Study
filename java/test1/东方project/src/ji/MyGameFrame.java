package ji;

import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class MyGameFrame extends Frame {
    Image bg=GameUtil.getImage("images/bg.png");
    Image plane=GameUtil.getImage("images/plane.png");

    //初始化窗口
    public void launchFrame(){
        this.setTitle("东方自学文");
        this.setVisible(true); //窗口是默认不可建的
        this.setSize(500,500);//窗口大小
        this.setLocation(300,300);//窗口左上角坐标
        //关闭窗口
        this.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });
    }

    @Override
    public void paint(Graphics g) {
        g.drawImage(bg,0,0,500,500,null);
        g.drawImage(plane,200,200,30,30,null);
        System.out.println("生成");
}

    public static void main(String[] args) {
        MyGameFrame frame=new MyGameFrame();
        frame.launchFrame();
    }

}
