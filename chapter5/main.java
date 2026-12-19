package chapter5;

//Encapsulation is the process of hiding the internal details of an object and exposing only the necessary information to the outside world. In Java, encapsulation is achieved by using access modifiers (private, public, protected) to restrict access to the fields and methods of a class.

class BankAccount {
  private float balance;

  public float getBalance() {
    return balance;
  }
  // public void deposit(float amount) {
  //   if (amount > 0) {
  //     balance += amount;
  //   } else {
  //     System.out.println("Deposit amount must be positive.");
  //   }
  // }

}
public class main {
  public static void main(String[] args) {
    BankAccount account = new BankAccount();
    // account.deposit(1000);
    System.out.println(account.getBalance());

  }
}
