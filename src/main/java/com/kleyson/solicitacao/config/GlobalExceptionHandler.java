package com.kleyson.solicitacao.config;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ErroResponse> runtime(RuntimeException ex) {
        return ResponseEntity.badRequest().body(
                new ErroResponse(400, "Erro de regra de negócio", ex.getMessage())
        );
    }

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<ErroResponse> acessoNegado(AccessDeniedException ex) {
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(
                new ErroResponse(403, "Acesso negado", "Você não tem permissão para acessar este recurso")
        );
    }

    public record ErroResponse(
            int status,
            String erro,
            String mensagem
    ) {
    }
}