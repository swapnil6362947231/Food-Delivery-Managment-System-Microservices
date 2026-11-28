package com.example.demo.filter;




import com.example.demo.service.JwtService;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.function.HandlerFilterFunction;
import org.springframework.web.servlet.function.HandlerFunction;
import org.springframework.web.servlet.function.ServerRequest;
import org.springframework.web.servlet.function.ServerResponse;

@Component
public class JwtAuthenticationFilter
        implements HandlerFilterFunction<ServerResponse, ServerResponse> {

    private final JwtService jwtService;

    public JwtAuthenticationFilter(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    @Override
    public ServerResponse filter(
            ServerRequest request,
            HandlerFunction<ServerResponse> next) throws Exception {

        String authHeader = request.headers()
                .firstHeader("Authorization");

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {

            return ServerResponse.status(401)
                    .body("Missing or invalid Authorization header");
        }

        String token = authHeader.substring(7);

        if (!jwtService.isTokenValid(token)) {

            return ServerResponse.status(401)
                    .body("Invalid or expired JWT token");
        }

        return next.handle(request);
    }
}