package com.sbs;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@SpringBootApplication
public class TestsbsApplication {

	public static void main(String[] args) {
		SpringApplication.run(TestsbsApplication.class, args);
		System.out.println("password is");
		System.out.println(new BCryptPasswordEncoder().encode("1234"));
	}

}
