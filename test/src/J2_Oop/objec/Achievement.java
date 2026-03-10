package J2_Oop.objec;

public class Achievement {
    int num;
    String name;
    double chinese;
    double math;
    double english;
    double ave;

    public Achievement(int num, String name, double chinese, double math, double english) {
        this.num = num;
        this.name = name;
        this.chinese = chinese;
        this.math = math;
        this.english = english;
    }

    public void jiSuan(){
        this.ave=(this.chinese+this.math+this.english)/3;
        System.out.println(this.num+'\t'+this.name+'\t'+this.chinese+'\t'+this.math+'\t'+this.english+'\t'+
                String.format("%.6f",this.ave));
    }

    public static void main(String[] args) {
        Achievement stu1=new Achievement(1,"张三",91.5,98.0,89.0);
        Achievement stu2=new Achievement(2,"李四",96.0,98.5,93.0);
        Achievement stu3=new Achievement(3,"王五",97.0,100.0,98.5);
        Achievement stu4=new Achievement(4,"钱六",77.0,83.0,81.0);
        System.out.println("学号"+'\t'+"姓名"+'\t'+"语文"+'\t'+"数学"+'\t'+"英语"+'\t'+"平均分");
        stu1.jiSuan();
        stu2.jiSuan();
        stu3.jiSuan();
        stu4.jiSuan();
    }
}
