package J2_Oop.yaosu;

public class JiaGe {
    int hevn;
    final double jia=4.98;

    public String toString() {
        double a;
        a=this.hevn*jia/500;
        return "红色的苹果被称为“糖心富士”，每500克"+jia+"元，" +
                "买了"+hevn+"克“糖心富士”，需支付"+String.format("%.1f",a)+"元";
    }

    public JiaGe(int hevn) {
        this.hevn = hevn;
    }

    public static void main(String[] args) {
        JiaGe s1=new JiaGe(2500);
        System.out.println(s1);
    }
}
