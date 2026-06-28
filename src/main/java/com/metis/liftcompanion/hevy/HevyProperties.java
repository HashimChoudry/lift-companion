package com.metis.liftcompanion.hevy;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "hevy.api")
public record HevyProperties(String baseUrl, String key) {
}
