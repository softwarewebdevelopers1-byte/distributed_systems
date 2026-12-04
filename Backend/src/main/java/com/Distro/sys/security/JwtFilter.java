package com.Distro.sys.security;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.Distro.sys.enums.RedisPrefixes;
import com.Distro.sys.projections.JwtPayloadProjection;
import com.Distro.sys.repositories.UserRepo;
import com.Distro.sys.security.jwt.Jwt;
import com.Distro.sys.services.redis.RedisService;

import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtFilter extends OncePerRequestFilter {

    private static final String BEARER_PREFIX = "Bearer ";
    private static final Duration CACHE_TTL = Duration.ofMinutes(15);

    private final Jwt jwtService;
    private final UserRepo userRepo;
    private final RedisService redisService;

    public JwtFilter(Jwt jwtService, UserRepo userRepo, RedisService redisService) {
        this.jwtService = jwtService;
        this.userRepo = userRepo;
        this.redisService = redisService;
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain) throws ServletException, IOException {

        String authHeader = request.getHeader("Authorization");

        if (authHeader == null || !authHeader.startsWith(BEARER_PREFIX)) {
            filterChain.doFilter(request, response);
            return;
        }

        String rawToken = authHeader.substring(BEARER_PREFIX.length()).trim();
        if (rawToken.isEmpty()) {
            writeUnauthorized(response, "Missing bearer token");
            return;
        }

        try {
            String subject = jwtService.GetUserName(rawToken);

            if (subject != null && SecurityContextHolder.getContext().getAuthentication() == null) {
                JwtPayloadProjection payload = loadCachedJwtData(subject);

                if (payload != null && jwtService.IsTokenValid(rawToken, payload)) {
                    List<SimpleGrantedAuthority> authorities = List.of(new SimpleGrantedAuthority("ROLE_USER"));
                    UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
                            payload, null, authorities);
                    authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                    SecurityContextHolder.getContext().setAuthentication(authentication);
                } else {
                    SecurityContextHolder.clearContext();
                    writeUnauthorized(response, "Invalid or expired JWT token");
                    return;
                }
            }
        } catch (JwtException | IllegalArgumentException ex) {
            SecurityContextHolder.clearContext();
            writeUnauthorized(response, "Invalid or expired JWT token");
            return;
        }

        filterChain.doFilter(request, response);
    }

    private JwtPayloadProjection loadCachedJwtData(String subject) {
        String cacheKey = RedisPrefixes.AUTH_TOKEN_PREFIX + subject;

        return redisService.getObjectKeyValue(cacheKey, JwtPayloadProjection.class)
                .orElseGet(() -> {
                    JwtPayloadProjection projection = userRepo.findByUserName(subject).orElse(null);
                    if (projection != null) {
                        redisService.saveKeyObjectWithTtl(cacheKey, projection, CACHE_TTL);
                    }
                    return projection;
                });
    }

    private void writeUnauthorized(HttpServletResponse response, String message) throws IOException {
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        response.setContentType("application/json");
        response.getWriter().write("{\"error\":\"Unauthorized\",\"message\":\"" + message + "\"}");
    }
}
