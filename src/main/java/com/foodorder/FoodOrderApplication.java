package com.foodorder;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@SpringBootApplication
public class FoodOrderApplication {

    private static final Logger logger = LoggerFactory.getLogger(FoodOrderApplication.class);

    public static void main(String[] args) {
        SpringApplication.run(FoodOrderApplication.class, args);
        logger.info("========================================");
        logger.info("  Food Order Application Started!");
        logger.info("  Backend running on http://localhost:8080");
        logger.info("========================================");
    }
}
