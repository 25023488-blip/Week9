package org.example;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BankAccount {
    private static final Logger logger = LoggerFactory.getLogger(BankAccount.class);

    private String accountId;
    private double balance;

    public BankAccount(String accountId, double initialBalance) {
        this.accountId = accountId;
        this.balance = initialBalance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            logger.info("Nạp tiền thành công: +{} | Số dư mới: {}", amount, balance);
        } else {
            logger.warn("Cảnh báo: Số tiền nạp không hợp lệ: {}", amount);
        }
    }

    public void withdraw(double amount) {
        logger.debug("Đang xử lý rút tiền: AccountID={}, Amount={}", accountId, amount);

        if (amount > balance) {
            logger.error("Lỗi giao dịch: Số dư không đủ (Yêu cầu: {}, Hiện có: {})", amount, balance);
        } else if (amount <= 0) {
            logger.warn("Cảnh báo: Số tiền rút phải lớn hơn 0");
        } else {
            balance -= amount;
            logger.info("Rút tiền thành công: -{} | Số dư còn lại: {}", amount, balance);
        }
    }
}