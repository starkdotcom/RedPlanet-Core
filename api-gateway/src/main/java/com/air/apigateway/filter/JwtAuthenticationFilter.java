package com.air.apigateway.filter;

import com.air.apigateway.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@Component
public class JwtAuthenticationFilter implements GlobalFilter, Ordered {

     @Autowired
    private JwtUtil jwtUtil;

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        System.out.println("=======> GATEWAY INTERCEPTED REQUEST PATH: " + exchange.getRequest().getURI().getPath());
        String path = exchange.getRequest().getURI().getPath();

        // 🔓 Allow auth endpoints without JWT
        if (path.startsWith("/auth/") || path.equals("/auth")) {
            return chain.filter(exchange);
        }

        String authHeader = exchange.getRequest()
                .getHeaders()
                .getFirst(HttpHeaders.AUTHORIZATION);

        // ❌ Missing or invalid Authorization header
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            return unauthorized(exchange, "Missing or invalid Authorization header");
        }

        String token = authHeader.substring(7);

        // ❌ Invalid token
        if (!jwtUtil.validateToken(token)) {
            return unauthorized(exchange, "Invalid or expired token");
        }

        // ✅ Extract data
        String username = jwtUtil.extractUsername(token);
        String role = jwtUtil.extractRole(token);

        // ✅ Mutate request with user info
        ServerWebExchange mutatedExchange = exchange.mutate()
                .request(exchange.getRequest().mutate()
                        .header("X-User", username)
                        .header("X-Role", role != null ? role : "")
                        .build())
                .build();

        return chain.filter(mutatedExchange);
    }

    private Mono<Void> unauthorized(ServerWebExchange exchange, String message) {
        exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
        // Optional: you can also write a JSON response body here
        return exchange.getResponse().setComplete();
    }

    @Override
    public int getOrder() {
        return -1; // run before default filters
    }
}