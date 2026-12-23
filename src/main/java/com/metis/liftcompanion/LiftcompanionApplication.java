package com.metis.liftcompanion;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class LiftcompanionApplication {

  public static void main(String[] args) {
    SpringApplication.run(LiftcompanionApplication.class, args);
  }
}
