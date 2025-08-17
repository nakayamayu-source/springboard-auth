package com.example.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
    	http
        .authorizeHttpRequests(auth -> auth
            .requestMatchers("/login").permitAll()  // ログインページは全員OK
            .anyRequest().authenticated()           // それ以外は認証必須
        )
        .formLogin(form -> form
            .loginPage("/login")                     // ログインページURL
            .defaultSuccessUrl("/home", true)       // 認証成功後の遷移先は "/" 以外のURLにする（例：/home）
            .permitAll()
        )
        .logout(logout -> logout
            .logoutSuccessUrl("/login?logout")
            .permitAll()
            );

        return http.build();
    }
}
