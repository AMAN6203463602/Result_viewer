package com.result.view.result_viewer.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.DefaultSecurityFilterChain;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity)throws Exception{
//        httpSecurity.csrf(csrf->csrf.disable());
        httpSecurity.authorizeHttpRequests(httprequest->
                httprequest.requestMatchers("admin/add-result").authenticated()
                        .requestMatchers("admin/add-result-action").authenticated()
                        .anyRequest().permitAll()
                )
//                .formLogin(Customizer.withDefaults());
                .formLogin(formlogin->
                        formlogin.loginPage("/user-login")
                                .loginProcessingUrl("/do-login")
                                .successForwardUrl("/admin/result-page")

                                .permitAll()
                        ).logout(logout->
                        logout.logoutUrl("/user-logout")
                                .logoutSuccessUrl("/user-login?logout")
                                .permitAll()
                );

        DefaultSecurityFilterChain bulid=httpSecurity.build();
        return bulid;

    }
}
