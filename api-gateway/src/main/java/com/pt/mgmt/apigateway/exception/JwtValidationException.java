package com.pt.mgmt.apigateway.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.net.NoRouteToHostException;

@RestControllerAdvice
public class JwtValidationException {

    @ExceptionHandler(WebClientResponseException.Unauthorized.class)
    public Mono<Void> handleUnauthorizedException(ServerWebExchange exchange) {
        exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
        return exchange.getResponse().setComplete();
    }

    @ExceptionHandler(NoRouteToHostException.class)
    public ResponseEntity<String> handleNoRouteToHost(NoRouteToHostException ex) {
        return ResponseEntity.status(HttpStatus.BAD_GATEWAY)
                .body("Cannot reach the patient-service. Please check network.");
    }
}
