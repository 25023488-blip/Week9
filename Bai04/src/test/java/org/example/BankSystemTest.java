package org.example;
import org.example.BankAccount;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import org.junit.jupiter.api.Test;

class BankSystemTest {
    @Test
    void testIntegration() {
        BankAccount account = new BankAccount("TEST", 100.0);
        assertDoesNotThrow(() -> {
            account.deposit(50);
            account.withdraw(30);
        });
    }
}