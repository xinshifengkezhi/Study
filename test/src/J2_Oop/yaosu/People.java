package J2_Oop.yaosu;

public class People {
    protected void work(){
        System.out.println("每个人都要认真工作");
    }
}

class Teacher extends People{
    @Override
    protected void work() {
        super.work();
        System.out.println("教师要认真授课");
    }
}

class Student extends People{
    @Override
    protected void work() {
        super.work();
        System.out.println("学生要好好工作");
    }
}

class test3{
    public static void main(String[] args) {
        wk(new Teacher());
        wk(new Student());
    }
    private static void wk(People a){
        a.work();
    }
}