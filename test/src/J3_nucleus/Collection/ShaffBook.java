package J3_nucleus.Collection;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;

public class ShaffBook {
    int id;
    String name;

    public ShaffBook(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public String toString() {
        return "《"+name+"》";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ShaffBook shaffBook = (ShaffBook) o;
        return id == shaffBook.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    protected static ShaffBook obj(int id,String name ){
        return new ShaffBook(id,name);
    }
}

class BookName{
    public static void main(String[] args) {
        ShaffBook sh1=ShaffBook.obj(1,"水浒传");
        ShaffBook sh2=ShaffBook.obj(2,"三国演义");
        ShaffBook sh3=ShaffBook.obj(3,"西游记");
        ShaffBook sh4=ShaffBook.obj(4,"红楼梦");
        ShaffBook sh5=ShaffBook.obj(5,"莎士比亚诗选");

        Set set=new HashSet();
        set.add(sh3);
        set.add(sh5);
        set.add(sh1);
        set.add(sh4);
        set.add(sh2);

        set.remove(sh5);

        Iterator it=set.iterator();
        while (it.hasNext()){
            System.out.println(it.next());
        }
    }
}
