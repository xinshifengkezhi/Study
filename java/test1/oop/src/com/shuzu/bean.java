package com.shuzu;

import com.sun.org.apache.xml.internal.serializer.ToStream;

public class bean {
    public static void main(String[] args) {
        emp[] emps={
                new emp(1001,"马波",19,"机械","1-28"),
                new emp(1001,"马波",19,"机械","1-28"),
                new emp(1001,"马波",19,"机械","1-28")
        };

        for(emp e:emps){
            System.out.println(e);
        }
    }
}

class emp{
    private int id;
    private String name;
    private int age;
    private String job;
    private String date;

    @Override
    public String toString() {
        return "emp{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", job='" + job + '\'' +
                ", date='" + date + '\'' +
                '}';
    }

    public emp(int id, String name, int age, String job, String date) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.job = job;
        this.date = date;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getJob() {
        return job;
    }

    public void setJob(String job) {
        this.job = job;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }
}
