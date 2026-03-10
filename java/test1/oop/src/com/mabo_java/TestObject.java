package com.mabo_java;

import com.sun.xml.internal.bind.v2.TODO;
import com.sun.xml.internal.ws.assembler.jaxws.TerminalTubeFactory;

import java.util.Objects;

public class TestObject  extends Object {
    int id;
    String name;
    String pwd;

    public TestObject(int id, String name, String pwd) {
        this.id = id;
        this.name = name;
        this.pwd = pwd;
    }

    /**
     * public String toString()
     * {
     * return"账户名："+name+"密码"+pwd;
     * }
     */
    public static void main(String[] args) {
        /**TestObject t2=new TestObject(132,"马波","111111");
         System.out.println(t2.toString());
         System.out.println(t2);
         TestObject t1=new*/
        TestObject t1 = new TestObject(132, "马波", "111111");
        TestObject t2 = new TestObject(132, "马波", "111111");
        System.out.println(t1.toString());
        System.out.println(t2.toString());
        System.out.println(t1.equals(t2));
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        TestObject that = (TestObject) o;
        return id == that.id &&
                Objects.equals(name, that.name) &&
                Objects.equals(pwd, that.pwd);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, pwd);
    }
}