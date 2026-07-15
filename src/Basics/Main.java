package Basics;

class Student {
    String name;
    int age;

    Student(String name, int age) {
    	
    System.out.println("constructor");
        this.name = name;
        this.age = age;
        
    }


    public String toString() {
    	System.out.println("overriden toString");
        return "Student{name='" + name + "', age=" + age + "}";
    }
}

public class Main {
    public static void main(String[] args) {
        Student s = new Student("Sneha", 25);
        System.out.println(s);//reference address
        //automatically take it is string 
    }
}

