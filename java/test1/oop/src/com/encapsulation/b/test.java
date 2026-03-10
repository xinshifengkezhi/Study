package com.encapsulation.b;

public class test {
    public static void main(String[] args) {
        feng u=new feng(99,"马波",true);
        u.setId(100);
        u.setName("马波");
        u.setMan(true);
        System.out.println(u.getId());
        System.out.println(u.getName());
        System.out.println(u.isMan());
    }
}
