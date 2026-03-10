package J2_Oop.objec;

public class Piao {
    String name;
    int age;
    int price;

    public Piao(String name, int age, int price) {
        this.name = name;
        this.age = age;
        this.price = price;
    }

    public void chu(){
        System.out.println(this.name+'\t'+this.age+"    "+'\t'+this.price);
    }

    public static void main(String[] args) {
        Piao p1=new Piao("李明",20,40);
        Piao p2=new Piao("钱丽",16,20);
        Piao p3=new Piao("周刚",8,20);
        Piao p4=new Piao("吴红",32,40);
        System.out.println("姓名"+'\t'+"年龄"+'\t'+"票价（元）");
        System.out.println("------------------------------------");
        p1.chu();
        p2.chu();
        p3.chu();
        p4.chu();
    }
}
