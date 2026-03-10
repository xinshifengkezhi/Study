package J3_nucleus.Except;

public class DianMing {
    static void dian() throws KuangKe {
        System.out.println("张三，李四，王五");
        throw new KuangKe("王五");
    }

    public static void main(String[] args) {
        try {
            dian();
        } catch (KuangKe kuangKe) {
            System.out.println(kuangKe);
        }
    }
}

class KuangKe extends Exception{
    private String name;

    public KuangKe( String a) {
        this.name=a;
    }

    @Override
    public String toString() {
        return "王五旷课";
    }
}