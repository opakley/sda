package com.kleyson.solicitacao.config;

import jakarta.servlet.http.HttpServletResponse;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;

@Configuration
public class SecurityExceptionConfig {

    public static void configurar(HttpSecurity http) throws Exception {
        http.exceptionHandling(exception -> exception
                .authenticationEntryPoint((request, response, authException) -> {
                    response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                    response.setContentType("application/json");
                    response.getWriter().write("""
                            {
                              "status": 401,
                              "erro": "Não autorizado",
                              "mensagem": "Token ausente, inválido ou expirado"
                            }
                            """);
                })
                .accessDeniedHandler((request, response, accessDeniedException) -> {
                    response.setStatus(HttpServletResponse.SC_FORBIDDEN);
                    response.setContentType("application/json");
                    response.getWriter().write("""
                            {
                              "status": 403,
                              "erro": "Acesso negado",
                              "mensagem": "Você não tem permissão para acessar este recurso"
                            }
                            """);
                })
        );
    }
}