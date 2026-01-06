package org.example.entities;

public abstract class Student {
    public Student(){}

    private String name;
    private int age;
    private int grade;


    public String getName(){
        return this.name;
    }
    public void setName(String name){
        this.name=name;
    }

    public int getAge(){
        return this.age;
    }
    public void setAge(int age){
        this.age=age;
    }

    public int getGrade(){
        return this.grade;
    }
    public void setGrade(int grade){
        this.grade=grade;
    }

    public void Dosmth(){
        System.out.println();
    }

}
