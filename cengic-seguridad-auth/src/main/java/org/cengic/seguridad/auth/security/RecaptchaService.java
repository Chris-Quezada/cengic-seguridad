package org.cengic.seguridad.auth.security;

import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

@Service
public class RecaptchaService {

    @Value("${recaptcha.secret}")
    private String secretKey;

    @Value("${recaptcha.verify-url}")
    private String verifyUrl;

    private final RestTemplate restTemplate = new RestTemplate();

    public boolean validateCaptcha(String recaptchaResponse) {

        MultiValueMap<String, String> params = new LinkedMultiValueMap<>();
        params.add("secret", secretKey);
        params.add("response", recaptchaResponse);

        Map<String, Object> googleResponse =
                restTemplate.postForObject(verifyUrl, params, Map.class);

        System.out.println("GOOGLE RESPONSE => " + googleResponse);

        if (googleResponse == null) {
            return false;
        }

        return (Boolean) googleResponse.get("success");
    }
}


