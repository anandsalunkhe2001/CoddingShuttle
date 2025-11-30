package com.coddingshuttle.homework.homeWork1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class HomeWork1Application implements CommandLineRunner {

    @Autowired
    CakeBaker cakeBaker;

	public static void main(String[] args) {
		SpringApplication.run(HomeWork1Application.class, args);
	}

    @Override
    public void run(String... args) throws Exception {
        cakeBaker.bakeCake();
    }
}
