import java.util.Scanner;

class Student {

    String name;
    int id;

    void getInfo(Scanner sc) {
        System.out.print("Enter name: ");
        name = sc.nextLine();

        System.out.print("Enter ID: ");
        id = sc.nextInt();
    }

    void display() {
        System.out.println(name);
        System.out.println(id);
    }
}

public class Demo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Student s1 = new Student();

        s1.getInfo(sc);
        s1.display();

        sc.close();
    }
}