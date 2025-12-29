package com.example.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.actuate.metrics.web.client.ObservationRestTemplateCustomizer;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
public class GatewayApplication {

	public static void main(String[] args) {
		SpringApplication.run(GatewayApplication.class, args);
	}

    @Bean
    public RestTemplate restTemplate(ObservationRestTemplateCustomizer observationRestTemplateCustomizer) {
        RestTemplate template=new RestTemplate();
        observationRestTemplateCustomizer.customize(template);
        return template;
    }


}
