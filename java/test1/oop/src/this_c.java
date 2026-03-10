import java.util.Scanner;
public class this_c {
    int a,b,c;

    this_c(){
        System.out.println("正要初始化的对象："+this);
    }
    this_c(int a,int b){
        this();
        this.a=a;
        this.b=b;
    }
    this_c(int a,int b,int c){
        this(a,b);
        this.sing();
        this.c=c;
    }
    void sing(){
        System.out.println("听会歌儿吧！");
    }
    void eat(){
        System.out.println("当前对象："+this);
        System.out.println("你妈妈喊你回家吃饭了");
    }

    public static void main(String[] args) {
        Scanner x=new Scanner(System.in);
        int k,n,t;
        k=x.nextInt();
        n=x.nextInt();
        t=x.nextInt();
        this_c hi=new this_c(k,n,t);
        hi.eat();
    }
}
