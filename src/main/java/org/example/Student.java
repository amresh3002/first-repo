package org.example;

public class Student {
    String name;
    int rollNo;

    Student(int rollNo){
        this.rollNo = rollNo;
    }
    Student(){

    }

    public void walk() {
        System.out.println("i can walk");
    }
    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", rollNo=" + rollNo +
                '}';
    }
}
