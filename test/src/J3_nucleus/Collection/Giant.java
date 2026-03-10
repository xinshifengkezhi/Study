package J3_nucleus.Collection;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

class NBA {
    String sportsman;
    String nickname;
    double score;
    double rebound;
    double secondary;

    public NBA(String sportsman, String nickname, double score, double rebound, double secondary) {
        this.sportsman = sportsman;
        this.nickname = nickname;
        this.score = score;
        this.rebound = rebound;
        this.secondary = secondary;
    }

    @Override
    public String toString() {
        return sportsman+'\t'+
                nickname+'\t'+
                score+'\t'+
                rebound+'\t'+
                secondary;
    }
}


public class Giant {
    public static void main(String[] args) {
        NBA p1=new NBA("乔丹","飞人/神",30.1,6.2,5.3);
        NBA p2=new NBA("拉塞尔","指环王",15.1,22.5,4.3);
        NBA p3=new NBA("贾巴尔","天钩",24.6,11.2,3.6);
        NBA p4=new NBA("张伯伦","篮球皇帝",30.1,22.9,4.4);
        NBA p5=new NBA("约翰逊","魔术师",19.5,7.2,11.2);
        NBA p6=new NBA("伯德","大鸟",24.3,10.0,6.3);
        NBA p7=new NBA("邓肯","石佛",20.7,11.4,3.2);
        NBA p8=new NBA("科比","黑曼巴",25.1,5.3,4.7);
        NBA p9=new NBA("奥尼尔","大鲨鱼",23.7,10.9,2.5);
        NBA p10=new NBA("奥拉朱旺","大梦",21.8,11.1,2.5);

        Collection collection=new ArrayList();
        collection.add(p1);
        collection.add(p2);
        collection.add(p3);
        collection.add(p4);
        collection.add(p5);
        collection.add(p6);
        collection.add(p7);
        collection.add(p8);
        collection.add(p9);
        collection.add(p10);

        System.out.println("------------------NBA历史十大巨星--------------------");
        System.out.println("球员"+'\t'+"绰号"+'\t'+"得分"+'\t'+"篮板"+'\t'+"助攻");

        Iterator it=collection.iterator();
        while(it.hasNext()){
            System.out.println(it.next());
        }
    }
}
