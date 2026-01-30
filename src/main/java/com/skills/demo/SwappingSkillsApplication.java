package com.skills.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@ComponentScan(basePackages = {"com.skills.demo", "Controller", "Service", "Repository", "Model", "Dto", "Security", "Config", "Exception"})
@EnableJpaRepositories(basePackages = "Repository")
@EntityScan(basePackages = "Model")
public class SwappingSkillsApplication {

	public static void main(String[] args) {
		SpringApplication.run(SwappingSkillsApplication.class, args);
	}

}
