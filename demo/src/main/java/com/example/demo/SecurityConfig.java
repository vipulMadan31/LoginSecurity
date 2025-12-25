package com.example.demo;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
    //here, we will create different users and thier roles
    @Bean
    public InMemoryUserDetailsManager userDetailsManager(){
        UserDetails vipul = User.builder().username("Vipul").password("{noop}test123").roles("EMPLOYEE").build();
        UserDetails naina = User.builder().username("Naina").password("{noop}test123").roles("EMPLOYEE", "Manager").build();
        UserDetails maa = User.builder().username("Maa").password("{noop}test123").roles("EMPLOYEE", "Manager", "Admin").build();
        //create diff users like this
        //noop, keeps pass as it is
        return new InMemoryUserDetailsManager(vipul, naina, maa);
        //create a user detail manager and return
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http){
        http.authorizeHttpRequests(configurer->
                configurer.requestMatchers("/").hasRole("EMPLOYEE")//no need for get here, any can work
                        .requestMatchers("/").hasRole("EMPLOYEE")
                        .requestMatchers("/showManagers").hasRole("Manager")
                        .requestMatchers("/showAdmins").hasRole("Admin")
                          .anyRequest().authenticated())
                .formLogin(form->
                        form.loginPage("/login").loginProcessingUrl("/authenticateTheUser").permitAll())
                    .logout(logout -> logout.permitAll())
                .exceptionHandling(configurer -> configurer.accessDeniedPage("/accessDenied"));
                //remember @{} works only in thymeleaf, and this is java

        //just add this here
        return http.build();
    }
}
