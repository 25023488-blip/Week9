package org.example;

public class Main {
    public static void main(String[] args) {
        BankAccount account = new BankAccount("KH-001", 1000.0);

        account.deposit(500.0);
        account.deposit(-50.0);
        account.withdraw(200.0);
        account.withdraw(2000.0);
    }
}