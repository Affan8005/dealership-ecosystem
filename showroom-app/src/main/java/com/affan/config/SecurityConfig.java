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

                        // Only SUPER_ADMIN can add new user
                        .requestMatchers("/auth/register").hasRole("SUPER_ADMIN")

                        // User management: SUPER_ADMIN only
                        .requestMatchers("/users/**")
                        .hasRole("SUPER_ADMIN")

                        // Create cars
                        .requestMatchers(HttpMethod.POST, "/cars/**")
                        .hasAnyRole("SHOWROOM_ADMIN", "SUPER_ADMIN")

                        // Update cars
                        .requestMatchers(HttpMethod.PUT, "/cars/**")
                        .hasAnyRole("SHOWROOM_ADMIN", "SUPER_ADMIN")

                        // Delete cars
                        .requestMatchers(HttpMethod.DELETE, "/cars/**")
                        .hasAnyRole("SHOWROOM_ADMIN", "SUPER_ADMIN")

                        // Read car data
                        .requestMatchers(HttpMethod.GET, "/cars/**")
                        .hasAnyRole(
                                "SHOWROOM_USER",
                                "SHOWROOM_ADMIN",
                                "SUPER_ADMIN"
                        )

                        // Cross-app spare-part data: admins only
                        .requestMatchers("/car-parts/**")
                        .hasAnyRole("SHOWROOM_ADMIN", "SUPER_ADMIN")

                        // Cross-app servicing data: admins only
                        .requestMatchers("/car-service/**")
                        .hasAnyRole("SHOWROOM_ADMIN", "SUPER_ADMIN")

                        // Deny all unlisted requests
                        .anyRequest().permitAll()
                )

                .sessionManagement(session->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))

                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class)

                .build();

//                .httpBasic(Customizer.withDefaults());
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
