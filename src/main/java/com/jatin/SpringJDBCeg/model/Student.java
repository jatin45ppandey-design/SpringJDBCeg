package com.jatin.SpringJDBCeg.model;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
//import org.springframework.stereotype.Controller;

@Component
@Scope("prototype")
public class Student
{
    private int age;
    private int rollNo;
    private String name;

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getRollNo() {
        return rollNo;
    }

    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Student{" +
                "age=" + age +
                ", rollNo=" + rollNo +
                ", name='" + name + '\'' +
                '}';
    }
}
