package J2_Oop.packageNEI;

public class Animal2 {
    void eat(){     }
}

class test8{
    public static void main(String[] args) {
        Animal2 a1=new Animal2(){
            void eat(){
                System.out.println("猫吃鱼，狗吃肉");
            }
        };
        a1.eat();
    }
}
