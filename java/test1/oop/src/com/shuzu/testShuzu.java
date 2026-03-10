package com.shuzu;

public class testShuzu {
    public static void main(String[] args) {
        int s[];
        s=new int[10];
        for (int i=0;i<10;i++)
        {
            s[i]=2*i+i*i;
        }
        for(int i=0;i<10;i++)
        {
            System.out.print(" "+s[i]);
        }
        System.out.println("\n");
        Man mans[]=new Man[10];
        for(int i=0;i<10;i++){
            mans[i]= new Man(i,11*i);
        }
        for(int i=0;i<10;i++)
        {
            System.out.print(" "+mans[i].getId());
            System.out.print(" "+mans[i].getAge());
            System.out.println("\n");
        }
    }


}

class Man{
    private int age;
    private int id;

    public Man(int age, int id) {
        this.age = age;
        this.id = id;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}
