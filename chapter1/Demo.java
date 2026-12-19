package chapter1;

public class Demo {
  public static void main(String[] args) {
    Car c1 = new Car();
    Car c2 = new Car();
    Car c3 = new Car();

    c1.brand = "BMW";
    c2.brand = "Audi";
    c3.brand = "Mercedes";

    c1.color = "Red";
    c2.color = "Blue";
    c3.color = "Black";

    c1.drive();
    c2.drive();
    c3.drive();
  }
}

class Car {
  String brand;
  String color;

  void drive() {
    System.out.println(brand + " " + color + " Car is driving");
  }
}