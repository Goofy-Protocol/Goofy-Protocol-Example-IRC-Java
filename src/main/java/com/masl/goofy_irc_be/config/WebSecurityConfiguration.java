package com.masl.goofy_irc_be.config;

import com.masl.goofy_protocol_commons.config.BaseWebSecurityConfiguration;
import com.masl.goofy_irc_be.auth.GoofyAuthFilter;
import jakarta.servlet.DispatcherType;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.HeadersConfigurer;

@Configuration
public class WebSecurityConfiguration extends BaseWebSecurityConfiguration {
    public WebSecurityConfiguration(GoofyAuthFilter goofyAuthFilter, Environment env) {
        super(goofyAuthFilter, env);
    }

    @Override
    public HttpSecurity doFilter(HttpSecurity http, boolean testProfile, boolean devProfile) {
        return http
            .authorizeHttpRequests(auth -> {
                // Only for integration tests
                if (testProfile) {
                    auth
                        .requestMatchers("/api/test/**").permitAll();
                }

                // Only for dev or integration tests
                if (testProfile || devProfile) {
                    auth
                        .requestMatchers("/h2-console/**").permitAll()
                        .requestMatchers("/swagger-ui.html").permitAll()
                        .requestMatchers("/swagger-ui/**").permitAll()
                        .requestMatchers("/v3/api-docs/**").permitAll();

                    // H2-Console
                    http.headers(headers -> headers.frameOptions(HeadersConfigurer.FrameOptionsConfig::sameOrigin));
                }

                // Streaming Responses
                auth.dispatcherTypeMatchers(DispatcherType.ASYNC).permitAll();

                // Default values
                auth
                    .requestMatchers("/").permitAll() // Redirect to Frontend
                    .requestMatchers("/api/ws").permitAll() // WebSocket Connection
                    .requestMatchers("/api/general/**").permitAll() // General Info of IRC Server
                    .requestMatchers("/api/register/**").permitAll() // Registration of Users
                    .requestMatchers("/api/user/**").permitAll() // User Info
                    .requestMatchers("/api/chatroom/**").hasRole(ROLES.OUTSIDE_ENTITY) // Chat Rooms
                    .requestMatchers("/api/priv/**").hasRole(ROLES.OUTSIDE_ENTITY) // Friend Requests & DMs
                    .requestMatchers("/api/redirect/**").permitAll() // Redirect Links for Service Login/Config/Access
                    .requestMatchers("/api/admin/**").hasRole(ROLES.ADMIN)
                    .anyRequest().hasRole(ROLES.ADMIN);
            }
        );
    }
}