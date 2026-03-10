package com.mabo_java;

import java.sql.SQLOutput;

public class override {
    public static void main(String[] args) {
        Horse h=new Horse();
        h.run();
    }
}
class Vehicle{
    public void run(){
        System.out.println("跑......");
        String abc;
    }

    public Vehicle getVehicle(){
        return null;
    }
}

class Horse extends Vehicle{
    @Override
    public void run(){
        System.out.println("dddddr");
    }
    public Horse getVehicle(){
        return null;
    }
}
class Plane extends Vehicle{
    public void run() {
        System.out.println("飞");
    }
}