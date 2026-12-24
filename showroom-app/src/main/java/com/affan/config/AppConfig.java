package com.affan.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.ExchangeFilterFunction;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class AppConfig {

    private static final Logger log = LoggerFactory.getLogger(AppConfig.class);

    private ExchangeFilterFunction loggingFilter(String serviceName) {

        return (request, next) -> { // returns the filter (intercepts the outgoing requests)

            log.debug("Sending {} request to {}", request.method(), serviceName);

            return next.exchange(request) // returns mono i.e. the response or error

                    .doOnNext(response -> { // why so many if because we are logging here and to check which error is thrown and return appropriate log message that's why

                        if (response.statusCode().is5xxServerError())
                            log.error("{} returned {}", serviceName, response.statusCode());

                        else if (response.statusCode().is4xxClientError())
                            log.warn("{} returned {}", serviceName, response.statusCode());

                        else
                            log.debug("{} returned {}", serviceName, response.statusCode());
                    })

                    .doOnError(error ->
                            log.error("Exchange with {} failed {}", serviceName, error.getClass().getSimpleName()));
        };
    }

    @Bean
    public WebClient partClient( @Value("${app.spare-part.url}") String url) {

        return WebClient.builder()
                .baseUrl(url)
                .filter(loggingFilter("Spare Part App"))
                .build();
    }

    @Bean
    public WebClient serviceClient(@Value("${app.servicing.url}") String url) {

        return WebClient.builder()
                .baseUrl(url)
                .filter(loggingFilter("Servicing App"))
                .build();
    }

}
