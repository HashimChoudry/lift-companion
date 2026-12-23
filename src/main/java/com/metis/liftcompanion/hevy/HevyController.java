package com.metis.liftcompanion.hevy;

import org.springframework.web.bind.annotation.*;
import tools.jackson.databind.JsonNode;

@RestController
@RequestMapping("/api/hevy")
public class HevyController {
  private final HevyClient client;

  public HevyController(HevyClient client) {
    this.client = client;
  }

  @GetMapping("/me")
  public JsonNode me() {
    return client.getUserInfo();
  }

  @GetMapping("/workouts")
  public JsonNode workouts(
      @RequestParam(defaultValue = "1") int page, @RequestParam(defaultValue = "5") int pageSize) {
    return client.getWorkouts(page, pageSize);
  }

  @GetMapping("/workout/{id}")
  public JsonNode workout(@PathVariable String id) {
    return client.getWorkout(id);
  }

  @GetMapping("/routines")
  public JsonNode routines(
      @RequestParam(defaultValue = "1") int page, @RequestParam(defaultValue = "5") int pageSize) {
    return client.getRoutines(page, pageSize);
  }

  @GetMapping("/exercise-templates")
  public JsonNode exerciseTemplates(
      @RequestParam(defaultValue = "1") int page, @RequestParam(defaultValue = "5") int pageSize) {
    return client.getExerciseTemplates(page, pageSize);
  }
}
