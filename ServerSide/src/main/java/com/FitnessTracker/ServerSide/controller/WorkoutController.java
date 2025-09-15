package com.FitnessTracker.ServerSide.controller;

import com.FitnessTracker.ServerSide.DTO.WorkoutDTO;
import com.FitnessTracker.ServerSide.entity.Workout;
import com.FitnessTracker.ServerSide.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/workouts")
public class WorkoutController {

    Logger logger = LoggerFactory.getLogger(WorkoutController.class);

    @Autowired
    private UserService userService;

    @GetMapping("/{userId}")
    public List<WorkoutDTO> getUserWorkouts(@PathVariable String userId) {
        logger.info("Fetching workouts for user ID: {}", userId);
        return userService.getUserWorkouts(userId);
    }

    @PostMapping("/{userId}")
    public WorkoutDTO addWorkoutToUser(@PathVariable String userId, @RequestBody Workout workout) {
        logger.info("Adding workout for user ID: {}", userId);
        return userService.addWorkoutToUser(userId, workout);
    }

    @DeleteMapping("/{userId}/{workoutId}")
    public void deleteWorkoutFromUser(@PathVariable String userId, @PathVariable String workoutId) {
        logger.info("Deleting workout with id: {} for user ID: {}", workoutId, userId);
        userService.deleteWorkout(userId, workoutId);
    }
}
