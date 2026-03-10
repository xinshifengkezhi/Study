public class test2 {
    public static void main(String[] args) {
        boolean biaoji;
        int t=0;
        int i=(int)(Math.random()*6+1);
        int j=(int)(Math.random()*6+1);
        int k=(int)(Math.random()*6+1);
        if(i+j+k>10)
            biaoji=true;
        else
            biaoji=false;
        if(biaoji)
        {
            int x;
            for(x=0;x<10;x++)
                System.out.println(x);
        }
        else {
            t = (int) (Math.random() * 6 + 1);
            while (t > 3) {
                t = t <<1;
                if (t > 100)
                break;
            }
        }
        System.out.println("t="+t);
        System.out.println("i+j+k="+(i+j+k));

    }
}
