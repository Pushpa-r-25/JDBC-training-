package com.learn.jdbc.model;

public class Student {
    private int id;
    private String name;
    private String age;
    private String grade;

    // creat constructor
    public Student() {

    }
    public Student(int id, String name, String age, String grade) {
       this.id = id;
        this.name = name;
        this.age = age;
        this.grade = grade;
    }
    //  define getter and setter
    public int getId() {return id;}
    public void setId(int id) {this.id = id;}

    public String getName() {return name;}
    public void setName(String name) {this.name = name;}

    public String getAge() {return age;}
    public void setAge(String age) {this.age = age;}

    public String getGrade() {return grade;}
    public void setGrade(String grade) {this.grade = grade;}

    @Override
    public String toString() {
        return String.format("Student {id=%d, name=%s, age=%s, grade=%s}", id, name, age, grade);
    }


    }


