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
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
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
                        .requestMatchers("/service-auth/login").permitAll()

                        // Only SUPER_ADMIN can add new user
                        .requestMatchers("/service-auth/register").hasRole("SUPER_ADMIN")

                        // User management: SUPER_ADMIN only
                        .requestMatchers("/servicing-users/**")
                        .hasRole("SUPER_ADMIN")

                        // Create servicing records
                        .requestMatchers(HttpMethod.POST, "/service/**")
                        .hasAnyRole("SUPER_ADMIN", "SERVICING_ADMIN")

                        // Update servicing records
                        .requestMatchers(HttpMethod.PUT, "/service/**")
                        .hasAnyRole("SUPER_ADMIN", "SERVICING_ADMIN")

                        // Partially update servicing records
                        .requestMatchers(HttpMethod.PATCH, "/service/**")
                        .hasAnyRole("SUPER_ADMIN", "SERVICING_ADMIN")

                        // Delete servicing records
                        .requestMatchers(HttpMethod.DELETE, "/service/**")
                        .hasAnyRole("SUPER_ADMIN", "SERVICING_ADMIN")

                        // Read servicing records
                        .requestMatchers(HttpMethod.GET, "/service/**")
                        .hasAnyRole(
                                "SUPER_ADMIN",
                                "SERVICING_ADMIN",
                                "SERVICING_USER",
                                "SHOWROOM_ADMIN"
                        )

                        // Cross-app spare-part data: admins only
                        .requestMatchers(HttpMethod.GET, "/service-parts/**")
                        .hasAnyRole("SUPER_ADMIN", "SERVICING_ADMIN")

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
        DaoAuthenticationProvider daoAuth =
                new DaoAuthenticationProvider(userDetailsService);

        daoAuth.setPasswordEncoder(new BCryptPasswordEncoder(12));

        return daoAuth;
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) {

        return config.getAuthenticationManager();

    }


}
