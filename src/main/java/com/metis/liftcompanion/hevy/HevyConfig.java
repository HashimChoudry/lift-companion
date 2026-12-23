package com.metis.liftcompanion.hevy;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.ExchangeFilterFunction;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class HevyConfig {
  private static final Logger log = LoggerFactory.getLogger(HevyConfig.class);

  @Bean
  public WebClient hevyWebClient(WebClient.Builder builder, HevyProperties props) {

    return builder
        .baseUrl(props.baseUrl())
        .defaultHeader("api-key", props.key())
        .filter(logExchanges())
        .build();
  }

  private ExchangeFilterFunction logExchanges() {
    return (request, next) -> {
      long start = System.nanoTime();
      log.debug("Outbound Hevy {} {}", request.method(), request.url());
      return next.exchange(request)
          .doOnNext(clientResponse ->
              log.debug(
                  "Inbound Hevy {} {} [{}] in {}ms",
                  request.method(),
                  request.url(),
                  clientResponse.statusCode(),
                  start))
          .doOnError(err -> log.warn("Hevy {} {} failed", request.method(), request.url(), err));
    };
  }
}
