package J3_nucleus.Except;

public class ChuShu {
    static int num1 = 25;
    static int num2 = 0;
    static int result;

    public static void division() throws ArithmeticException {
        result = num1 / num2;
    }

    public static void main(String[] args) {
        try {
            division();
        } catch (ArithmeticException ae) { // catch��
            System.out.println("0不能作为除数");
        }
    }
}
