package org.cengic.seguridad.auth.config;

import java.util.concurrent.TimeUnit;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.CacheControl;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurerAdapter;

@Configuration
public class WebMvcConfig extends WebMvcConfigurerAdapter {

	@Value("${spring.thymeleaf.cache}")
	private boolean isCacheable;
	
	@Override
	public void addResourceHandlers(ResourceHandlerRegistry registry) {
		if (isCacheable) {
			registry.addResourceHandler("/css/**").addResourceLocations("classpath:/static/css/").setCacheControl(CacheControl.maxAge(365, TimeUnit.DAYS));
			registry.addResourceHandler("/fonts/**").addResourceLocations("classpath:/static/fonts/").setCacheControl(CacheControl.maxAge(365, TimeUnit.DAYS));
			registry.addResourceHandler("/img/**").addResourceLocations("classpath:/static/img/").setCacheControl(CacheControl.maxAge(365, TimeUnit.DAYS));
			registry.addResourceHandler("/js/**").addResourceLocations("classpath:/static/js/").setCacheControl(CacheControl.maxAge(365, TimeUnit.DAYS));
			registry.addResourceHandler("/webfonts/**").addResourceLocations("classpath:/static/webfonts/").setCacheControl(CacheControl.maxAge(365, TimeUnit.DAYS));
		}
	}

}
