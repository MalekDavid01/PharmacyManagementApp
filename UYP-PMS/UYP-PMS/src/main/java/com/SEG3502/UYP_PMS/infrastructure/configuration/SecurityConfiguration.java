package com.SEG3502.UYP_PMS.infrastructure.configuration;

import com.SEG3502.UYP_PMS.infrastructure.security.JwtAuthenticationFilter;
import com.SEG3502.UYP_PMS.infrastructure.security.UserDetailsServiceImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.configuration.WebSecurityCustomizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@Profile("!no-auth")
@EnableWebSecurity
public class SecurityConfiguration {

    private final UserDetailsServiceImpl userDetailsService;
    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    public SecurityConfiguration(UserDetailsServiceImpl userDetailsService,
                                 JwtAuthenticationFilter jwtAuthenticationFilter) {
        this.userDetailsService = userDetailsService;
        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http
                .csrf(csrf -> csrf.disable())
                .sessionManagement(sess ->
                        sess.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )
                .authenticationProvider(authenticationProvider())
                .authorizeHttpRequests(auth -> auth
                        // endpoints that do not require JWT
                        .requestMatchers("/auth/**").permitAll()

                        // role protected paths
                        .requestMatchers("/usermanagement/**").hasRole("ADMINISTRATOR")

                        .requestMatchers("/patientmanagement/getpatientexists/**").hasAnyRole("PHARMACIST", "AGENT")
                        .requestMatchers("/patientmanagement/**").hasAnyRole("PHARMACIST")

                        .requestMatchers("/drugreportgeneration/**").hasAnyRole("PHARMACIST")

                        .requestMatchers("/medicationmanagement/**").hasAnyRole("PHARMACIST", "AGENT")

                        .requestMatchers("/prescribermanagement/**").hasAnyRole("PHARMACIST", "AGENT")

                        .requestMatchers("/prescriptionmanagement/prescriptions/*/setverified").hasRole("PHARMACIST")
                        .requestMatchers("/prescriptionmanagement/prescriptions/*/setretrieved").hasRole("PHARMACIST")
                        .requestMatchers("/prescriptionmanagement/**").hasAnyRole("PHARMACIST", "AGENT")

                        .anyRequest().authenticated()
                )
                // no httpBasic, no formLogin
                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public WebSecurityCustomizer webSecurityCustomizer() {
        return web -> web.ignoring().requestMatchers(
                "/resources/**",
                "/css/**",
                "/js/**",
                "/images/**",
                "/vendor/**",
                "/fonts/**",
                "/swagger-ui/**",
                "/v3/**"
        );
    }

    @Bean
    public DaoAuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
        authProvider.setUserDetailsService(userDetailsService);
        authProvider.setPasswordEncoder(passwordEncoder());
        return authProvider;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return NoOpPasswordEncoder.getInstance(); // keep for now since you already used it
    }
}