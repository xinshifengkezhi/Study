/**
 * 创建一个类，该类无法通过构造方法创造对象，只能通过该类提供的getInstance()静态方法获得该类对象
 */
package J2_Oop.objec;

public class GetDemo {
    private GetDemo() {

    }

    public static Demo getInstance() {
        return new Demo();
    }
}
