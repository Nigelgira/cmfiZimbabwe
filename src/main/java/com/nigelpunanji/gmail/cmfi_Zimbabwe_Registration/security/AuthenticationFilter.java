package com.nigelpunanji.gmail.cmfi_Zimbabwe_Registration.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.NonNull;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Slf4j
@Component
public class AuthenticationFilter extends OncePerRequestFilter {

    @Autowired
    private JwtUtilis jwtUtilis;

    @Autowired
    private CustomUserDetailsService customUserDetailsService;

    @Override
    protected void doFilterInternal(@NonNull HttpServletRequest request,
                                    @NonNull HttpServletResponse response,
                                    @NonNull FilterChain filterChain) throws ServletException, IOException {

        // --- START: Crucial check for CORS preflight OPTIONS requests ---
        // If the request method is OPTIONS, allow it to pass through immediately
        // without attempting to extract or validate a token.
        // This ensures that the CORS preflight request is handled by the CorsFilter
        // and the permitAll() rule in SecurityConfig.
        if (HttpMethod.OPTIONS.matches(request.getMethod())) {
            log.debug("Permitting OPTIONS request for CORS preflight: {}", request.getRequestURI());
            filterChain.doFilter(request, response);
            return; // Stop further processing in this filter
        }
        // --- END: Crucial check for CORS preflight OPTIONS requests ---


        // --- START: Original token processing logic for non-OPTIONS requests ---
        String token = jwtUtilis.getTokenFromHeader(request);

        if (token != null && jwtUtilis.isValidJwtToken(token)) {
            try {
                String username = jwtUtilis.getUsernameFromJwtToken(token);
                // Assuming you might want to use role and id later, keeping them for now
                // String role = (String) jwtUtilis.getClaimFromJwtToken(token, "role");
                // String id = (String) jwtUtilis.getClaimFromJwtToken(token, "id");

                UserDetails userDetails = customUserDetailsService.loadUserByUsername(username);

                if (userDetails != null) {
                    UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
                            userDetails, null, userDetails.getAuthorities());
                    authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                    SecurityContextHolder.getContext().setAuthentication(authentication);
                    log.info("User authenticated successfully: {}", username);
                } else {
                    // This scenario indicates a valid token but user not found in the database.
                    // Log a warning and clear the context. The request will proceed unauthenticated.
                    log.warn("User details not found for username from token: {}", username);
                    SecurityContextHolder.clearContext();
                }

            } catch (UsernameNotFoundException e) {
                // This exception is thrown by loadUserByUsername if the user doesn't exist
                log.warn("User not found with username from token: {}", jwtUtilis.getUsernameFromJwtToken(token));
                SecurityContextHolder.clearContext(); // Clear context if user is not found
            } catch (Exception e) {
                // Catch any other exceptions during token processing (e.g., invalid claims)
                log.error("Error processing JWT token: {}", e.getMessage());
                SecurityContextHolder.clearContext(); // Clear context on other errors
            }
        } else {
            // Log when no valid token is found (for non-OPTIONS requests)
            log.debug("No valid JWT token found in request or token is invalid.");
            SecurityContextHolder.clearContext(); // Ensure context is clear if no valid token
        }
        // --- END: Original token processing logic for non-OPTIONS requests ---

        // Continue the filter chain for all requests (OPTIONS handled above,
        // authenticated/unauthenticated based on token for others)
        filterChain.doFilter(request, response);
    }
}