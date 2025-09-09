package com.spring.transaction.management;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import org.springframework.transaction.annotation.RollbackOn;

@SpringBootApplication
@EnableTransactionManagement(rollbackOn = RollbackOn.ALL_EXCEPTIONS)
public class SpringBootTransactionManagementApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringBootTransactionManagementApplication.class, args);
	}

}
