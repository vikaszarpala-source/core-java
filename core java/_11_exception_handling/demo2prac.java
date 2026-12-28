package _11_exception_handling;

public class demo2prac {
     public static void main(String[] args) {
         class BankAccount {
             int balance;

             void deposit(int amount) {
                 balance = balance + amount;

             }
         }
        BankAccount bankAccount = null;
         bankAccount.deposit(1000);

     }

}

/*Exception in thread "main" java.lang.NullPointerException: Cannot invoke
 "exception_handling.demo2prac$1BankAccount.deposit(int)" because "bankAccount" is null

	at exception_handling.demo2prac.main(demo2prac.java:14)
*/