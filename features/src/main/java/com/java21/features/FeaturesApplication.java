package com.java21.features;

import com.java21.features.example.RecordTest;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class FeaturesApplication {

	public static void main(String[] args) {
//		SpringApplication.run(FeaturesApplication.class, args);


		// Records test
		RecordTest.TestRecord();
	}
}