package com.divank.wgputzplan;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class WgPutzplanApplication {

	public static void main(String[] args) {
		SpringApplication.run(WgPutzplanApplication.class, args);
	}

}
