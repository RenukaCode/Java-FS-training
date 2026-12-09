// Class, object demo
class Student{
    String name;
    int age;
    int rollno;

    void study(){
        System.out.println(name + "is studying");
    }

    void displayDetails(){
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Rollno: " + rollno);
    }
}
public class Day2{
    public static void main(String[] args){
        Student s1 = new Student();
        s1.name = "Cyclops";
        s1.age = 22;
        s1.rollno = 101;
        s1.study();
        s1.displayDetails();

        Student s2 = new Student();
        s2.name = "Scott";
        s2.age = 22;
        s2.rollno = 102;
        s2.study();
        s2.displayDetails();
    }
}
// output: 
        // Name: Cyclops
        // Age: 22
        // Rollno: 101
        // Scottis studying
        // Name: Scott
        // Age: 22
        // Rollno: 102



// Encapsulation
class Student{
    private String name;
    private int age;
    private int rollno;
    public void SetName(String name){
        this.name = name;
    }
    public void SetAge(int age){
        if(age>0){
            this.age = age;
        } else{
            System.out.println("Invalid Age");
        }
    }
    public void SetRollno(int rollno){
        this.rollno = rollno;
    }

    public String getName(){
        return name;
    }
    public int getAge(){
        return age;
    }
    public int getRollno(){
        return rollno;
    }
    public void displayDetails(){
        System.out.println("Name: "+ name);
        System.out.println("Age: " + age);
        System.out.println("Rollno: " + rollno);
    }
}

class Day2{
    public static void main(String[] args){
        Student s1 = new Student();
        s1.SetName("Cyclops");
        s1.SetAge(22);
        s1.SetRollno(101);
        System.out.println("Name: " + s1.getName());
        System.out.println("Age : " + s1.getAge());
        System.out.println("Rollno: " + s1.getRollno());
        s1.displayDetails();
    } 
}
// - Setter: Used to set or update private variables.
// - Getter: Used to retrieve private variables.
// - this: Refers to the current object.



// Inheritance
class Animal{
    void eat(){
        System.out.println("Animal is eating");
    }
}
class Dog extends Animal{
    void bark(){
        System.out.println("Dog is barking");
    }
}
public class Day2{
    public static void main(String[] args){
        Dog d = new Dog();
        d.eat();
        d.bark();
    }
}
// Output: 
        // Animal is eating
        // Dog is barking



// Polymorphism using method overloading
class Calculator{
    int add(int a, int b){
        return a + b;
    }
    int add(int a, int b, int c){
        return a + b + c;
    }
    double add(double a, double b){
        return a + b;
    }
}
class Day2{
    public static void main(String[] args){
        Calculator cal = new Calculator();
        System.out.println(cal.add(2,3));             // 5
        System.out.println(cal.add(20,30,40));     // 90
        System.out.println(cal.add(40.0,20.0));      // 60.0
    }
}



// Polymorphism using method overriding
class Animal{
    void sound(){
        System.out.println("Animal makes a sound");
    }
}
class Dog extends Animal{
    @Override
    void sound(){
        System.out.println("DOg barks");
    }
}
class Cat extends Animal{
    @Override
    void sound(){
        System.out.println("Cat meows");
    }
}
public class Day2{
    public static void main(String[] args){
        Animal a;
        a = new Dog();
        a.sound();      // Dog barks
        a = new Cat();
        a.sound();      // Cat meows
    }
}


// Abstraction using abstract class
abstract class Animal{
    abstract void sound();
}
class Dog extends Animal{
    @Override 
    void sound(){
        System.out.println("Dog barks");
    }
}
class Day2{
    public static void main(String[] args){
        Animal a = new Dog();
        a.sound();      // Dog barks
    }
}


// Abstraction using Interface
interface Payment{
    void pay();
}
class Card implements Payment{
    @Override 
    public void pay(){
        System.out.println("Payment using Credit card");
    }
}
class UPI implements Payment{
    @Override 
    public void pay(){
        System.out.println("Payment using UPI");
    }
}

class Day2{
    public static void main(String[] args){
        Payment p;
        p = new Card();
        p.pay();                          // Payment using Credit card
        p = new UPI();
        p.pay();                          // Payment using UPI
    }
}



class Animal{
    void eat(){
        System.out.println("Animal is eating");
    }
}
class Dog extends Animal{
    void eat(){
        System.out.println("DOg is eating");
    }
    void display(){
        // calls parent class method
        super.eat();
        // calls current class method
        this.eat();
    }
}
class Day2{
    public static void main(String[] args){
        Dog d = new Dog();
        d.display();
    }
}
// Output: 
        // Animal is eating
        // DOg is eating