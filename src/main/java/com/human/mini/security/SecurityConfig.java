package com.human.mini.security;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain SecurityFilterChain(HttpSecurity http) throws Exception {

        http.csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/",
                        "/login",
                        "/members",
                        "/css/**",
                        "/js/**",
                        "access-denied")
                    .permitAll()
                    .requestMatchers("/boards/**").hasRole("USER")
                    .requestMatchers("/managers/**").hasRole("ADMIN")
                    .anyRequest().authenticated()
            )
            .formLogin(form -> form
                .loginPage("/login")
                .loginProcessingUrl("/login")
                .defaultSuccessUrl("/",true)
                .failureUrl("/login?error")
                .permitAll())
            .logout(logout -> logout
                    .logoutUrl("/logout")
                    .invalidateHttpSession(true)
                    .deleteCookies("JSESSIONID")
                    .logoutSuccessUrl("/login?logout"))
            .exceptionHandling(exception -> exception
                .authenticationEntryPoint((request, response, autoException) -> {
                    response.sendRedirect("/login?message=needLogin");
                })
                
                .accessDeniedHandler((request, response, accessDeniedException) -> {
                    response.sendRedirect("/access=denied?error=noPermission");
                }));

        return http.build();
    }

}
