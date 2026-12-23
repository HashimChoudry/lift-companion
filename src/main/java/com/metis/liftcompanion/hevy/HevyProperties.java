package com.metis.liftcompanion.hevy;

import jakarta.validation.constraints.NotBlank;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

@ConfigurationProperties(prefix = "hevy.api")
@Validated
public record HevyProperties(
    @NotBlank String baseUrl, @NotBlank(message = "set the api key env var") String key) {}
