package com.paymentprocessingengine.filter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Set;

@Component
public class IdempotencyKeyFilter extends OncePerRequestFilter {
    private static final Set<String> IDEMPOTENT_PATHS = Set.of(
            "/api/v1/payments",
            "/api/v1/refunds"
    );
    private static final String IDEMPOTENCY_KEY = "idempotency-key";


    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            @NonNull HttpServletResponse response,
            @NonNull FilterChain filterChain) throws ServletException, IOException {
        String path = request.getRequestURI();
        String method = request.getMethod();

        if (isPaymentMethod(path, method)) {
            String key = request.getHeader(IDEMPOTENCY_KEY);

            if (key == null || key.isBlank()) {
                response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                response.setContentType("application/json");

                response.getWriter().write("""
                        {
                            "error": "Missing Idempotency-Key header"
                        }
                        """);

                return;
            }
        }
        filterChain.doFilter(request, response);
    }

    private boolean isPaymentMethod(String path, String method) {
        return IDEMPOTENT_PATHS.contains(path) && Set.of("POST", "PUT").contains(method);
    }
}