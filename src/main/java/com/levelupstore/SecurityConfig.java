package com.levelupstore;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http) throws Exception {

        http.authorizeHttpRequests(auth -> auth
                // Recursos y páginas públicas
                .requestMatchers(
                        "/",
                        "/catalogo",
                        "/catalogo/**",
                        "/login",
                        "/registro",
                        "/registro/**",
                        "/acceso-denegado",
                        "/css/**",
                        "/js/**",
                        "/webjars/**",
                        "/favicon.ico",
                        "/favicon.png"
                ).permitAll()
                // Ver el carrito puede seguir siendo público
                .requestMatchers(
                        HttpMethod.GET,
                        "/carrito"
                ).permitAll()
                // Para modificar el carrito se exige login
                .requestMatchers(
                        HttpMethod.POST,
                        "/carrito/**"
                ).authenticated()
                // Pedidos: cualquier usuario autenticado
                .requestMatchers(
                        "/pedido/**"
                ).authenticated()
                // Administración
                .requestMatchers(
                        "/articulo/**",
                        "/categoria/**",
                        "/plataforma/**",
                        "/usuario/**",
                        "/usuario-rol/**"
                ).hasRole("ADMIN")
                // Cualquier otra solicitud exige autenticación
                .anyRequest().authenticated()
        );

        http.formLogin(form -> form
                .loginPage("/login")
                .loginProcessingUrl("/login")
                .defaultSuccessUrl("/", true)
                .failureUrl("/login?error=true")
                .permitAll()
        );

        http.logout(logout -> logout
                .logoutUrl("/logout")
                .logoutSuccessUrl("/login?logout=true")
                .invalidateHttpSession(true)
                .deleteCookies("JSESSIONID")
                .permitAll()
        );

        http.exceptionHandling(exception -> exception
                .accessDeniedPage("/acceso-denegado")
        );

        return http.build();
    }
}
