package chapter6;

// inheritance is a fundamental concept in object-oriented programming that allows a class to inherit properties and behaviors from another class. In Java, inheritance is achieved using the "extends" keyword. The class that inherits is called the subclass (or derived class), and the class being inherited from is called the superclass (or base class).
class Animal {
  public void sound1() {
    System.out.println("Animal makes a sound");
  }
  public void eat() {
    System.out.println("Animal eats");
  }
}

class Dog extends Animal {
  // @Override
  void sound() {
    System.out.println("Dog barks");
  }
}

public class main {
   public static void main(String[] args) {
    Dog dog = new Dog();
    dog.eat(); // Output: Dog barks
    dog.sound();
   }
}
