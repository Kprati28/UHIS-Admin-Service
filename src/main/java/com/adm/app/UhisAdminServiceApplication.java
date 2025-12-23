package com.adm.app;

import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class UhisAdminServiceApplication {
	
	@Bean
	public ModelMapper modelMapper() {
		ModelMapper model =new ModelMapper();
		model.getConfiguration().setMatchingStrategy(MatchingStrategies.STRICT);
		return model;
	}

	public static void main(String[] args) {
		SpringApplication.run(UhisAdminServiceApplication.class, args);
	}

}
