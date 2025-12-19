package org.cengic.seguridad;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.support.SpringBootServletInitializer;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.config.annotation.web.configuration.EnableAuthorizationServer;

@SpringBootApplication
@EnableAuthorizationServer
public class CengicSeguridadAuthApplication extends SpringBootServletInitializer {
	
	public static void main(String[] args) {
		SpringApplication.run(CengicSeguridadAuthApplication.class, args);
	}
	
	@Override
	protected SpringApplicationBuilder configure(SpringApplicationBuilder application) {
		return application.sources(CengicSeguridadAuthApplication.class);
	}
	
//	@Bean
//	public CommandLineRunner generateHashOnStartup() {
//		return args -> {
//			PasswordEncoder encoder = new BCryptPasswordEncoder();
//
//			String password = "admin"; // CAMBIA AQUÍ LA CONTRASEÑA
//			String hash = encoder.encode(password);
//
//			System.out.println("========================================");
//			System.out.println("BCrypt HASH generado para: " + password);
//			System.out.println(hash);
//			System.out.println("========================================");
//		};
//	}
	
}
