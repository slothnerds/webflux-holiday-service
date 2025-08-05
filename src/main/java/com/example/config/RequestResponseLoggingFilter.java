
package com.example.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import org.springframework.web.server.WebFilter;
import org.springframework.web.server.WebFilterChain;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Component
public class RequestResponseLoggingFilter implements WebFilter {
    private static final Logger logger = LoggerFactory.getLogger(RequestResponseLoggingFilter.class);

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, WebFilterChain chain) {
        String id = UUID.randomUUID().toString();
        logger.info("[{}] -> {} {}", id, exchange.getRequest().getMethod(), exchange.getRequest().getURI());
        return chain.filter(exchange)
            .doOnSuccess(done -> logger.info("[{}] <- Completed: {}", id, exchange.getResponse().getStatusCode()))
            .doOnError(error -> logger.error("[{}] <- Error: {}", id, error.getMessage()));
    }
}
