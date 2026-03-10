import com.sun.xml.internal.bind.v2.model.core.ID;

public class sxt {
    int id;
    int age;
    String sname;

    public void study(){
        System.out.println("正在学习，勿扰！");
    }

    public void kickball(){
        System.out.println("踢球中，为我加油！");
    }

    public static void main(String[] args) {
        sxt s1=new sxt();
        System.out.println(s1.id);
        System.out.println(s1.sname);
        s1.id=1001;
        s1.sname="马波";
        System.out.println(s1.id);
        System.out.println(s1.sname);

        s1.study();
        s1.kickball();
    }
}

