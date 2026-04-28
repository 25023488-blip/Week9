package org.example;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class Main {
    private static final Logger logger = LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) {
        logger.info("Ứng dụng MathUtils đang khởi động...");

        try {
            logger.info("Đang cấu hình Hibernate...");

            logger.info("Tính toán thử nghiệm: 5 + 10 = {}", add(5, 10));

        } catch (Exception e) {
            logger.error("Có lỗi xảy ra: ", e);
        }
    }

    public static int add(int a, int b) {
        return a + b;
    }
}