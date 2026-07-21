package com.moksha.developer_growth_tracker;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class DeveloperGrowthTrackerApplication {

	public static void main(String[] args) {
		SpringApplication.run(DeveloperGrowthTrackerApplication.class, args);
	}

}
