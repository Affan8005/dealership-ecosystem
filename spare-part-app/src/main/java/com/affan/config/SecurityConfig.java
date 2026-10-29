package com.affan.config;

import com.affan.filter.JwtFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Autowired
    private UserDetailsService userDetailsService;

    @Autowired
    private JwtFilter jwtFilter;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) {
        return http

                .csrf(customizer -> customizer.disable())

                .authorizeHttpRequests(request -> request

                        // Authentication endpoints
                        .requestMatchers("/auth/login").permitAll()
                        .requestMatchers("/auth/register").hasRole("SUPER_ADMIN")

                        // User management: SUPER_ADMIN only
                        .requestMatchers("/users/**")
                        .hasRole("SUPER_ADMIN")

                        // Create spare parts
                        .requestMatchers(HttpMethod.POST, "/parts/**")
                        .hasAnyRole("SPARE_PART_ADMIN", "SUPER_ADMIN")

                        // Update spare parts
                        .requestMatchers(HttpMethod.PUT, "/parts/**")
                        .hasAnyRole("SPARE_PART_ADMIN", "SUPER_ADMIN")

                        // Delete spare parts
                        .requestMatchers(HttpMethod.DELETE, "/parts/**")
                        .hasAnyRole("SPARE_PART_ADMIN", "SUPER_ADMIN")

                        // Read spare parts
                        .requestMatchers(HttpMethod.GET, "/parts/**")
                        .hasAnyRole(
                                "SPARE_PART_USER",
                                "SPARE_PART_ADMIN",
                                "SUPER_ADMIN",
                                "SHOWROOM_ADMIN",
                                "SERVICING_ADMIN"
                        )

                        // Deny all unlisted requests
                        .anyRequest().permitAll()
                )

                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))

                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class)

//                .httpBasic(Customizer.withDefaults())

                .build();

    }

    @Bean
    public AuthenticationProvider authenticationProvider() {

        DaoAuthenticationProvider daoAuth = new DaoAuthenticationProvider(userDetailsService);

        daoAuth.setPasswordEncoder(new BCryptPasswordEncoder(12));

        return daoAuth;

    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) {

        return config.getAuthenticationManager();

    }

}
