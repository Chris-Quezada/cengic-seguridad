package org.cengic.seguridad.auth.util;



import org.cengic.seguridad.auth.security.RecaptchaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@Component
public class RecaptchaFilter extends OncePerRequestFilter {

    @Autowired
    private RecaptchaService recaptchaService;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

    	if ("/login".equals(request.getServletPath()) &&
    		    "POST".equalsIgnoreCase(request.getMethod())) {

    		    // Solo validar si proviene DEL FORMULARIO REAL
    		    if (request.getParameter("username") != null &&
    		        request.getParameter("password") != null) {

    		        String captchaResponse = request.getParameter("g-recaptcha-response");

    		        if (captchaResponse == null || captchaResponse.isEmpty()) {
    		            response.sendRedirect("/login?captchaError=Por+favor+verifique+el+captcha");
    		            return;
    		        }

    		        if (!recaptchaService.validateCaptcha(captchaResponse)) {
    		            response.sendRedirect("/login?captchaError=Captcha+incorrecto");
    		            return;
    		        }
    		    }
    		}

        filterChain.doFilter(request, response);
    }
}

