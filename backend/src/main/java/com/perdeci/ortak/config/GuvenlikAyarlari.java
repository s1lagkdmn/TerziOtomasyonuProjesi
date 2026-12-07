package com.perdeci.ortak.config;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.HttpStatusEntryPoint;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

/**
 * Başlangıç güvenlik ayarları. Giriş (token) altyapısı uyelik modülüyle eklenecek;
 * o zamana kadar yalnızca durum uçları herkese açık, geri kalan her şey kapalıdır.
 */
@Configuration
public class GuvenlikAyarlari {

    @Bean
    SecurityFilterChain guvenlikZinciri(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .cors(Customizer.withDefaults())
                .sessionManagement(s -> s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(yetki -> yetki
                        .requestMatchers("/api/durum", "/actuator/health").permitAll()
                        .anyRequest().authenticated())
                .exceptionHandling(h -> h.authenticationEntryPoint(new HttpStatusEntryPoint(HttpStatus.UNAUTHORIZED)));
        return http.build();
    }

    @Bean
    PasswordEncoder sifreKodlayici() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    CorsConfigurationSource corsConfigurationSource(
            @Value("${perdeci.cors.izinli-adresler}") List<String> izinliAdresler) {
        CorsConfiguration ayar = new CorsConfiguration();
        ayar.setAllowedOrigins(izinliAdresler);
        ayar.setAllowedMethods(List.of("GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS"));
        ayar.setAllowedHeaders(List.of("*"));
        UrlBasedCorsConfigurationSource kaynak = new UrlBasedCorsConfigurationSource();
        kaynak.registerCorsConfiguration("/api/**", ayar);
        return kaynak;
    }
}
