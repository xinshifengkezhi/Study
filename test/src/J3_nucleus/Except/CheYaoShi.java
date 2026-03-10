package J3_nucleus.Except;

public class CheYaoShi {

    public static void main(String[] args) {
        System.out.println("车主开始打开车门");
        try{
            Object yao=null;
            yao.toString();
        }catch(NullPointerException e){
            System.out.println("车主发现没带车钥匙");
        }
    }
}
