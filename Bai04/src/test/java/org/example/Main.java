package org.example;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Main {
    private static final Logger logger = LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) {
        logger.info("--- BẮT ĐẦU CHƯƠNG TRÌNH TÍCH HỢP BÀI 4 ---");

        BankAccount account = new BankAccount("SV-25023488", 1000.0);
        account.deposit(500.0);

        account.withdraw(5000.0);

        logger.info("--- KẾT THÚC KIỂM THỬ HỆ THỐNG ---");
    }
}