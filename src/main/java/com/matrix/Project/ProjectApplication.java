package com.matrix.Project;

import com.matrix.Project.service.JwtService;
import com.matrix.Project.model.entity.Authority;
import com.matrix.Project.model.entity.Customer;
import com.matrix.Project.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.thymeleaf.TemplateEngine;

import java.util.HashSet;
import java.util.Set;

@SpringBootApplication
@Slf4j
@RequiredArgsConstructor
@EnableFeignClients(basePackages = "com.matrix.Project")
public class ProjectApplication implements CommandLineRunner {
	private final TemplateEngine templateEngine;
	private final CustomerRepository customerRepository;
	private final BCryptPasswordEncoder passwordEncoder;
	private final JwtService jwtService;

	public static void main(String[] args) {
		SpringApplication.run(ProjectApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
//       Customer customer = customerRepository.findByUsername("nizi").get();
//        customer.setAccountNonExpired(true);
//  	customer.setAccountNonLocked(true);
// 		customer.setCredentialsNonExpired(true);
//		customer.setEnabled(true);
//		Authority authority = new Authority();
//		authority.setAuthority("ADMIN");
//		authority.setCustomer(customer);
//
//  	 Set<Authority> authorities = new HashSet<>();
//		authorities.add(authority);
//		customer.setAuthorities(authorities);
//		customerRepository.save(customer);
////		String token=jwtService.issueToken(customer);
////		customer.setIssueToken(token);
////		customer.setEmail("nizami1878@gmail.com");
//		System.out.println("JWT: " + token);
//		System.out.println(jwtService.verifyToken(token));
//		Customer customer = new Customer();
//		customer.setUsername("amad");
//		customer.setPassword(passwordEncoder.encode("123456"));
//		customer.setAccountNonExpired(true);
//		customer.setAccountNonLocked(true);
//		customer.setCredentialsNonExpired(true);
//		customer.setEnabled(true);
//
//		Authority authority = new Authority();
//		authority.setAuthority("ADMIN");
//		authority.setCustomer(customer);
//
//		Set<Authority> authorities = new HashSet<>();
//		authorities.add(authority);
//		customer.setAuthorities(authorities);
//		customerRepository.save(customer);
//		Authority authority1=new Authority();
//		authority1.setAuthority("USER");
//		authority1.setCustomer(customer);
//


}}
