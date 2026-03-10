public class fbnq {
    public static void main(String[] args) {
        int k;
        double a,sum=0;
        int j=0;
        for(k=0;k<10000;k++){
            while(true){
                int i=(int)(Math.random()*100);
                j++;
                if(i==19)break;
            }
            a=j/100;
            j=0;
            sum+=a;
        }
        sum/=10000;
        System.out.println("19出现的概率为："+sum);
    }
}
