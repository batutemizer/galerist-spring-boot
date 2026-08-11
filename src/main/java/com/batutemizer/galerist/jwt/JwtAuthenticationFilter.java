package com.batutemizer.galerist.jwt;

import io.jsonwebtoken.ExpiredJwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtService jwtService;
    private final UserDetailsService userDetailsService;

    public JwtAuthenticationFilter(
            JwtService jwtService,
            UserDetailsService userDetailsService) {

        this.jwtService = jwtService;
        this.userDetailsService = userDetailsService;
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException, IOException {

        String header = request.getHeader("Authorization");

        System.out.println("========== JWT FILTER ==========");
        System.out.println("REQUEST = " + request.getRequestURI());
        System.out.println("AUTHORIZATION HEADER = " + header);

        if (header == null || !header.startsWith("Bearer ")) {

            System.out.println("TOKEN YOK veya Bearer ile başlamıyor");

            filterChain.doFilter(request, response);
            return;
        }

        String token = header.substring(7);

        System.out.println("TOKEN GELDI");

        try {

            String username = jwtService.getUsernameFromToken(token);

            System.out.println("USERNAME = " + username);

            if (username != null &&
                    SecurityContextHolder.getContext().getAuthentication() == null) {

                UserDetails userDetails =
                        userDetailsService.loadUserByUsername(username);

                System.out.println(
                        "USER DB'DEN BULUNDU = " + userDetails.getUsername()
                );

                boolean valid = jwtService.isTokenValid(token);

                System.out.println("TOKEN VALID = " + valid);

                if (userDetails != null && valid) {

                    UsernamePasswordAuthenticationToken authentication =
                            new UsernamePasswordAuthenticationToken(
                                    userDetails,
                                    null,
                                    userDetails.getAuthorities()
                            );

                    System.out.println("AUTHENTICATION SET EDILIYOR");

                    SecurityContextHolder
                            .getContext()
                            .setAuthentication(authentication);

                    System.out.println(
                            "SECURITY CONTEXT'E AUTHENTICATION KONULDU"
                    );
                }
            }

        } catch (ExpiredJwtException ex) {

            System.out.println("TOKEN EXPIRED");

        } catch (Exception e) {

            System.out.println("TOKEN INVALID");
            System.out.println("HATA = " + e.getMessage());

            e.printStackTrace();
        }

        System.out.println("========== JWT FILTER BITTI ==========");

        filterChain.doFilter(request, response);
    }
}