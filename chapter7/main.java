package chapter7;

class Animal {
  void sound() {
    System.out.println("Animal makes a sound");
  }
}

class dog extends Animal {
  @Override
   void sound() {
    System.out.println("Dog barks");
  }
}

class cat extends Animal {
  @Override
   void sound() {
    System.out.println("Cat meows");
  }
}
public class main {
  public static void main(String[] args) {
    Animal animal = new dog();
    animal.sound(); 
    Animal animal2 = new cat();
    animal2.sound(); 
  }
}
