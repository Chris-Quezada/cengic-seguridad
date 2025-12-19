package org.cengic.seguridad.auth.mail.impl;

import java.io.UnsupportedEncodingException;
import java.util.Map;

import javax.mail.MessagingException;
import javax.mail.internet.MimeMessage;

import org.cengic.seguridad.auth.mail.MailSender;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.core.env.Environment;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Component;


//@Component
//@ConfigurationProperties(value = "classpath:application.properties")
public class MailSenderImpl {
//
//	@Autowired
//	private Environment env;
	
//	@Autowired
//	private JavaMailSender sender;
//
//	@Override
//	public void send(String subject, String text, Map<String, String> params, String... to) throws MessagingException, UnsupportedEncodingException {
//		MimeMessage message = sender.createMimeMessage();
//		MimeMessageHelper helper = new MimeMessageHelper(message, false, "utf-8");
//		
//		helper.setFrom(env.getProperty("spring.mail.username"), env.getProperty("modulo.name"));
//		
//		for (String string : to) {
//			helper.setTo(string);
//		}
//		
//		for (Map.Entry<String, String> entry: params.entrySet()) {
//			text = text.replace(entry.getKey(), entry.getValue());
//		}
//		
//		helper.setSubject(subject);
//		helper.setText(text, true);
//		
//		sender.send(message);
//	}
}
