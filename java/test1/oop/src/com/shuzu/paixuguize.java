package com.shuzu;

import java.util.Arrays;

public class paixuguize {
    public static void main(String[] args) {
        person[] p={
                new person(20,300,"马波"),
                new person(18,133,"王腾"),
                new person(31,145,"马正华")
        };
        Arrays.sort(p);
        System.out.println(Arrays.toString(p));
    }
}
class person implements Comparable {
    static int age;
    static int id;
    String name;

    public person(int age, int id, String name) {
        this.age = age;
        this.id = id;
        this.name = name;
    }

    public String toString() {
        return this.name;
    }

    public int compareTo(Object o) {
        person man = (person) o;
        if (this.age < person.age) {
            return -1;
        }
        if (this.age > person.age) {
            return 1;
        }
        return 0;
    }
}
