package com.mertcanspring.starter;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.scheduling.annotation.EnableScheduling;


@SpringBootApplication
@EnableScheduling
@EntityScan(basePackages = {"com.mertcanspring"})
@ComponentScan(basePackages = {"com.mertcanspring"})
//@EnableJpaRepositories(basePackages = {"com.mertcanspring"})
public class WsMukellefBaseApplication {

	public static void main(String[] args) {
		SpringApplication.run(WsMukellefBaseApplication.class, args);
	}

}
