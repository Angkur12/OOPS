package chapter1;

public class Demo {
  public static void main(String[] args) {
    // Car c1 = new Car();
    // Car c2 = new Car();
    // Car c3 = new Car();

    // c1.brand = "BMW";
    // c2.brand = "Audi";
    // c3.brand = "Mercedes";

    // c1.color = "Red";
    // c2.color = "Blue";
    // c3.color = "Black";

    // c1.drive();
    // c2.drive();
    // c3.drive();

    Student s1 = new Student("Angkur", 20);
    //s1.student("Angkur", 20);

    // s1.name = "Angkur";
    // s1.study();
  }
}

class Car {
  String brand;
  String color;

  void drive() {
    System.out.println(brand + " " + color + " Car is driving");
  }
}

//instance field means instance variable, which is a variable that is associated with an instance of a class. Each object created from the class has its own copy of the instance variables. In this example, `brand` and `color` are instance fields of the `Car` class.

// static field means static variable, only class er vetore kajj korbe

// final field means a variable that can only be assigned once. Once a final variable has been assigned, its value cannot be changed. Final fields are declared using the `final` keyword. In this example, there are no final fields in the `Car` class. no way to reassign the value of a final field after it has been initialized.

//method
class Student {
  String name;
  int age;
  static int count;
  final int id = 1001;

  Student(String name, int age) {
    this.name = name;
    this.age = age;
    System.out.println("Student name: " + name + ", age: " + age);
  }

  void study() {
    //System.out.println(name + " is studying");
  }
}

// constructors