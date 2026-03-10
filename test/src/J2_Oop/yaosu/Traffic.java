package J2_Oop.yaosu;

public class Traffic {
    protected final void rule(){
        System.out.println("请遵守“红的停，绿灯行");
    }
}

class JiDong extends Traffic{}

class FeiJiDong extends Traffic{}