package J3_nucleus.String;

public class Ckgjgy {

    static boolean onceCha(String a,String b){
        return a.indexOf(b)==a.lastIndexOf(b);
    }

    public static void main(String[] args) {
        String a="kdst";
        String b="kkts";
        System.out.println(onceCha(a,"k"));
        System.out.println(onceCha(b,"k"));
    }
}
