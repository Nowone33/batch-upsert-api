package com.example.bach_api;

import com.example.bach_api.infrastructure.external.config.ApiGouvProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties(value = {ApiGouvProperties.class})
public class BachApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(BachApiApplication.class, args);
	}

}
