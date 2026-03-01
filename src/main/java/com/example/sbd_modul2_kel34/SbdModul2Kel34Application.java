package com.example.sbd_modul2_kel34;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = "com.example.*")
public class SbdModul2Kel34Application {

	public static void main(String[] args) {
		SpringApplication.run(SbdModul2Kel34Application.class, args);
	}

}
