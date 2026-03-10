package J2_Oop.objec;

public class CreditCard {
    int id;
    int password;

    public CreditCard(int password){
        this.password=password;
    }

    public CreditCard(){
        this(123456);
    }

    public static void main(String[] args) {

    }
}
