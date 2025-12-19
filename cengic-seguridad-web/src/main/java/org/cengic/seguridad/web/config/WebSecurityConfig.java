package org.cengic.seguridad.web.config;

import org.cengic.seguridad.web.security.AuthenticationSuccessHandlerImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.security.oauth2.client.EnableOAuth2Sso;
import org.springframework.boot.autoconfigure.security.oauth2.resource.AuthoritiesExtractor;
import org.springframework.boot.autoconfigure.security.oauth2.resource.PrincipalExtractor;
import org.springframework.boot.autoconfigure.security.oauth2.resource.ResourceServerProperties;
import org.springframework.boot.autoconfigure.security.oauth2.resource.UserInfoTokenServices;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.oauth2.client.OAuth2ClientContext;
import org.springframework.security.oauth2.client.OAuth2RestTemplate;
import org.springframework.security.oauth2.client.filter.OAuth2ClientAuthenticationProcessingFilter;
import org.springframework.security.oauth2.client.token.grant.code.AuthorizationCodeResourceDetails;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;

@Configuration
@EnableOAuth2Sso
@EnableWebSecurity
@EnableGlobalMethodSecurity(prePostEnabled = true)
public class WebSecurityConfig extends WebSecurityConfigurerAdapter {

	@Value("${auth-server}/exit")
	private String logoutUrl;
	
	@Autowired
	private OAuth2ClientContext oauth2ClientContext;
	
	@Autowired
    private AuthorizationCodeResourceDetails authorizationCodeResourceDetails;
	
	@Autowired
    private ResourceServerProperties resourceServerProperties;
	
	@Autowired
	private AuthenticationSuccessHandlerImpl authenticationSuccessHandlerImpl;
	
	@Autowired
	private PrincipalExtractor principalExtractor;
	
	@Autowired
	private AuthoritiesExtractor authoritiesExtractor;
	
	@Override
	protected void configure(HttpSecurity http) throws Exception {
		http
			.logout()
				.logoutUrl("/salir")
				.logoutSuccessUrl(logoutUrl)
			.and()
				.authorizeRequests()
				.anyRequest().authenticated()
			.and()
	        	.addFilterAfter(filter(), BasicAuthenticationFilter.class)
			.csrf()
				.disable();
	}
	
	private OAuth2ClientAuthenticationProcessingFilter filter() {
        OAuth2ClientAuthenticationProcessingFilter oAuth2Filter = new OAuth2ClientAuthenticationProcessingFilter("/login");
        
        OAuth2RestTemplate oAuth2RestTemplate = new OAuth2RestTemplate(authorizationCodeResourceDetails, oauth2ClientContext);
        
        oAuth2Filter.setRestTemplate(oAuth2RestTemplate);
        UserInfoTokenServices userInfoTokenServices = new UserInfoTokenServices(resourceServerProperties.getUserInfoUri(), 
        																		resourceServerProperties.getClientId());
        userInfoTokenServices.setRestTemplate(oAuth2RestTemplate);
        userInfoTokenServices.setPrincipalExtractor(principalExtractor);
        userInfoTokenServices.setAuthoritiesExtractor(authoritiesExtractor);
        
        oAuth2Filter.setTokenServices(userInfoTokenServices);
        oAuth2Filter.setAuthenticationSuccessHandler(authenticationSuccessHandlerImpl);

        return oAuth2Filter;
    }
	
}
