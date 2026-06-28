package com.metis.liftcompanion.hevy;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class HevyConfig {

    @Bean
    public WebClient hevyWebClient(WebClient.Builder builder, HevyProperties props){
        if(props.key() == null || props.key().isBlank()){
            throw new IllegalStateException("Missing Hevy API Key, Set the env");
        }

        return builder
                .baseUrl(props.baseUrl())
                .defaultHeader("api-key",props.key())
                .build();
    }
}
