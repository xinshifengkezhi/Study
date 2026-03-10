/**
 * 强行向下转型的格式
 */
package J2_Oop.yaosu;

public class Animal {
    private String name;

    protected String getName() {
        return name;
    }

    protected void setName(String name) {
        this.name = name;
    }
}

class Eagle extends Animal{

    protected void eat(){
        System.out.println("向下俯冲快速捕获猎物");
    }
}

class Forg extends Animal{

    protected void eat() {
        System.out.println("伸出舌头捕捉猎物");
    }
}

class Locust extends Animal{

    protected void eat(){
        System.out.println("成群掠过庄稼一片荒芜");
    }
}

class test{
    public static void main(String[] args) {
        Animal eagle=new Eagle();
        eagle.setName("鹰");
        System.out.println(eagle.getName());
        ((Eagle) eagle).eat();

        Animal forg=new Forg();
        forg.setName("青蛙");
        System.out.println(forg.getName());
        ((Forg) forg).eat();

        Animal locust=new Locust();
        locust.setName("蝗虫");
        System.out.println(locust.getName());
        ((Locust) locust).eat();
    }
}