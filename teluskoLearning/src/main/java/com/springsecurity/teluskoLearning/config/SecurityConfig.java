package com.springsecurity.teluskoLearning.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.springsecurity.teluskoLearning.exception.CustomAccessDeniedHandler;
import com.springsecurity.teluskoLearning.exception.CustomAuthenticationHandling;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
	
	@Autowired
	private UserDetailsService userDetailsService;
	
	@Autowired
	private CustomAuthenticationHandling authenticationHandling;
	@Autowired
	private CustomAccessDeniedHandler accessDeniedHandler;
	
	@Autowired
	private JwtFilter jwtFilter;
	
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

//		http.csrf(csrf->csrf.disable());
//		http.authorizeHttpRequests(request->request.anyRequest().authenticated());
////		http.formLogin(Customizer.withDefaults());
//		http.httpBasic(Customizer.withDefaults());
//		
//		//SessionManagement
//		http.sessionManagement(session->session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
		
		//Using Builder Pattern
//		http
//			.csrf(csrf->csrf.disable())
//			.authorizeHttpRequests(req -> req.anyRequest().authenticated())
//			.httpBasic(Customizer.withDefaults())
//			.sessionManagement(s->s.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
//			
//		return http.build();
		System.out.println("Inside SecurityFilterChain Class");
		
		return http
			.csrf(csrf->csrf.disable())
			.sessionManagement(session->session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
			.authorizeHttpRequests(auth->
					auth
						.requestMatchers(HttpMethod.GET,"/course/**","/student/**").permitAll()
						.requestMatchers(HttpMethod.POST,"/login").permitAll()
						.requestMatchers(HttpMethod.POST,"/user/**").hasRole("ADMIN")
						.requestMatchers(HttpMethod.POST,"/course/**").hasRole("ADMIN")
						.requestMatchers(HttpMethod.POST,"/student/**").hasAnyRole("ADMIN","STUDENT")
						.anyRequest().authenticated())
			.exceptionHandling(ex->ex
					.authenticationEntryPoint(authenticationHandling)
					.accessDeniedHandler(accessDeniedHandler)
					)
			.httpBasic(Customizer.withDefaults())
			.addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class)	
			.build();
	}
	
	@Bean
	public AuthenticationProvider authenticationProvider() {
		System.out.println("Inside AuthenticationProvider Method");
		DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
//		provider.setPasswordEncoder(NoOpPasswordEncoder.getInstance());
		provider.setPasswordEncoder(new BCryptPasswordEncoder(12));
		provider.setUserDetailsService(userDetailsService);
		return provider;
	}
	
	@Bean
	public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
		return config.getAuthenticationManager();
	}
	
	//AuthenticationManger will communicate with AuthenticationProvider
	
//	@Bean
//	public UserDetailsService userDetailsService() {
//		
//		UserDetails user1 = User
//				.withDefaultPasswordEncoder()
//				.username("abhi")
//				.password("abhi@12")
//				.roles("USER")
//				.build();
//		
//		UserDetails user2 = User
//				.withDefaultPasswordEncoder()
//				.username("admin")
//				.password("1234@jio")	
//				.roles("ADMIN")
//				.build();
//		
//		return new InMemoryUserDetailsManager(user1,user2);
//	}
}
