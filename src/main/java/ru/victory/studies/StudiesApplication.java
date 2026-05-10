package ru.victory.studies;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "ru.victory")
public class StudiesApplication {

	public static void main(String[] args) {
		SpringApplication.run(StudiesApplication.class, args);
	}
}