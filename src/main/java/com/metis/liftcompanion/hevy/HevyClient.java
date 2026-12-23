package com.metis.liftcompanion.hevy;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import tools.jackson.databind.JsonNode;

@Service
public class HevyClient {

  private final WebClient webClient;

  public HevyClient(WebClient hevyWebClient) {
    this.webClient = hevyWebClient;
  }

  public JsonNode getUserInfo() {
    return webClient.get().uri("/v1/user/info").retrieve().bodyToMono(JsonNode.class).block();
  }

  public JsonNode getWorkouts(int page, int pageSize) {
    return webClient
        .get()
        .uri(uri ->
            uri.path("/v1/workouts")
                .queryParam("page", page)
                .queryParam("pageSize", pageSize)
                .build())
        .retrieve()
        .bodyToMono(JsonNode.class)
        .block();
  }

  public JsonNode getWorkout(String workoutId) {
    return webClient
        .get()
        .uri("/v1/workouts/{id}", workoutId)
        .retrieve()
        .bodyToMono(JsonNode.class)
        .block();
  }

  public JsonNode getRoutines(int page, int pageSize) {
    return webClient
        .get()
        .uri(uri ->
            uri.path("/v1/routines")
                .queryParam("page", page)
                .queryParam("pageSize", pageSize)
                .build())
        .retrieve()
        .bodyToMono(JsonNode.class)
        .block();
  }

  public JsonNode getExerciseTemplates(int page, int pageSize) {
    return webClient
        .get()
        .uri(uri ->
            uri.path("/v1/exercise_templates")
                .queryParam("page", page)
                .queryParam("pageSize", pageSize)
                .build())
        .retrieve()
        .bodyToMono(JsonNode.class)
        .block();
  }
}
