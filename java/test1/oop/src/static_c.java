import java.util.Scanner;

public class static_c {
    int id;
    static String name;

    static String  company="西安理工大学";
    public static_c(int id, String name){
        this.name=name;
        this.id=id;
    }
    public static void login(){
        System.out.println(name);
    }
    public static void printCompany(){
        System.out.println(company);
    }
    public static void main(String[] args) {
        static_c u=new static_c(132,"马波");
        static_c.printCompany();
        static_c.company="机械与精密仪器工程学院";
        static_c.printCompany();
        static_c.login();
    }
}
