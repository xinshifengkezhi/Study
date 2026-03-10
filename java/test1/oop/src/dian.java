import java.awt.*;

public class dian {
    double x;
    double y;
    double z;
    public dian(double _x,double _y,double _z){
        x=_x;
        y=_y;
        z=_z;
    }
    public double juli(dian p){
        double d=Math.sqrt((x-p.x)*(x-p.x)+(y-p.y)*(y-p.y)+(z-p.z)*(z-p.z));
        return d;
    }
    public static void main(String[] args) {
        dian p1= new dian(3.5,2.2,2.5);
        dian p2=new dian(0,0,0);
        System.out.println(p2.juli(p1));
        dian p3=p1;
        p3.x=5;
        System.out.println(p1.x);
    }
}
