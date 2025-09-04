package com.example.demo.Conf;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class Conf {
	@Bean
	RestTemplate getRestemplate() {
		RestTemplate restemplate = new RestTemplate();
		return restemplate;
	}

}
