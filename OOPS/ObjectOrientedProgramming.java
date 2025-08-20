package com.Ujjwal.OOPS;

import java.util.Arrays;

public class ObjectOrientedProgramming {
    public static void main(String[] args) {
//        int[] rollno = new int[5];
//        String[] name = new String[5];
//        int[] marks = new int[5];

//        Student[] students = new Student[5];
//        Student Kunal;
//        System.out.println(Arrays.toString(students));
        Student kunal = new Student(13,"HeyThere",23.6f);
//        Student rahul = new Student();
//        kunal.marks=45.5f;
//        kunal.name="Ujjwal Dixit";
//        kunal.rollno=1;
//        System.out.println(kunal);
        System.out.println(kunal.name);
        System.out.println(kunal.rollno);
        System.out.println(kunal.marks);
        Student random = new Student(kunal);
//        System.out.println(rahul.marks);
//        kunal.changeName("GoluBoss");
//        kunal.greeting();

    }
}
        class Student{
            int rollno;
            float marks;
            String name;

            void greeting(){
                System.out.println("Hello my name is "+this.name);
            }
            void changeName(String newName){
                name=newName;
            }
            Student(Student other){
                this.name=other.name;
                this.rollno=other.rollno;
                this.marks = other.marks;
            }
            Student(){
                this.rollno=12;
                this.name="Ujjwal";
                this.marks=67.8f;
            }
            Student(int roll , String nam, float marcs){
                rollno=roll;
                name=nam;
                marks=marcs;
            }
}
