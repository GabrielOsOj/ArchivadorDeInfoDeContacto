package com.gbInc.contact.persistence.configuration;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CoorsConfig implements WebMvcConfigurer {

	@Value("${user.origin}")
	String origins;
	
	@Override
	public void addCorsMappings(CorsRegistry registry) {
		
		String[] manyOrigins = this.origins.split(" ");
		
		registry.addMapping("/**")
				.allowedOrigins(manyOrigins)
				.allowedMethods("POST")
				.allowedHeaders("*")
				.allowCredentials(false);
		
	}

	
	
}
