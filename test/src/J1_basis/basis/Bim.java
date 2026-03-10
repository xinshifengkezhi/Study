/**
 * 根据BIM=体重/（身高*身高）计算BIM指数
 */
package J1_basis.basis;

public class Bim {
    String name;
    double high;
    double weight;


    public Bim(String name, double high, double weight) {
        this.name = name;
        this.high = high;
        this.weight = weight;
    }

    public void Reckon() {
        double bim;
        bim = weight / (high * high);
        System.out.println(name + "的BIM指数是" + bim);
        if (bim < 18.5) {
            System.out.println("体重过轻");
        }

        if (bim >= 18.5 && bim < 24.9) {
            System.out.println("正常范围");
        }

        if (bim >= 24.9 && bim < 29.9) {
            System.out.println("体重过重");
        }

        if (bim >= 29.9) {
            System.out.println("肥胖");
        }
    }

}

class Vct{
    public static void main(String[] args) {
        Bim p1=new Bim("小明",1.72,70);
        p1.Reckon();
    }
}

