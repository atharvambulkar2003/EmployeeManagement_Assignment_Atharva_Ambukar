package com.atharva;

import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class SpringbootemployeepracticeApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringbootemployeepracticeApplication.class, args);
	}
	
	@Bean
    ModelMapper modelMapper() {
		ModelMapper modelMapper = new ModelMapper();
	    modelMapper.getConfiguration()
	        .setMatchingStrategy(MatchingStrategies.LOOSE); 
	    return modelMapper;
    }

}
