package com.FitnessTracker.ServerSide.DTO;

import lombok.Data;

@Data
public class WorkoutDTO {
    private String workoutId;

    private String name;
    private int duration; // in minutes
    private int caloriesBurned;
    private String description;
    private int numberOfExercises;

    private String dateAndTime;

    private String userId;
}
