package br.unipar.frameworks.config;

import br.unipar.frameworks.security.JwtAuthenticationFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableMethodSecurity  // Habilita @PreAuthorize nos controladores
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtFilter;

    public SecurityConfig(JwtAuthenticationFilter jwtFilter) {
        this.jwtFilter = jwtFilter;
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            // Desabilita CSRF (API stateless com JWT, para não usar cookies)
            .csrf(csrf -> csrf.disable())
            // Sessão stateless
            .sessionManagement(sm -> sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .authorizeHttpRequests(auth -> auth
                // Rotas públicas de autenticação
                .requestMatchers("/api/auth/**").permitAll()
                // Admin requer role ADMIN ( e reforçado com @PreAuthorize)
                .requestMatchers("/api/admin/**").hasRole("ADMIN")
                // GET público para produtos e comentários 
                .requestMatchers(HttpMethod.GET, "/api/products/**", "/api/comments/**").permitAll()
                // POST/PUT/DELETE exigem autenticação
                .requestMatchers(HttpMethod.POST, "/api/products/**", "/api/comments/**").authenticated()
                .requestMatchers(HttpMethod.PUT, "/api/products/**").authenticated()
                .requestMatchers(HttpMethod.DELETE, "/api/admin/**").authenticated()
                // Bloqueia qualquer outra rota não mapeada
                .anyRequest().denyAll()
            )
            // Adiciona o filtro JWT antes do filtro padrão
            .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        // BCrypt para hash seguro de senhas
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }
}