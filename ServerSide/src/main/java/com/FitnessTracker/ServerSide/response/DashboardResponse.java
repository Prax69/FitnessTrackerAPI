package com.FitnessTracker.ServerSide.response;

import com.FitnessTracker.ServerSide.DTO.WorkoutDTO;
import com.FitnessTracker.ServerSide.entity.Workout;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DashboardResponse {
    private List<WorkoutDTO> recentWorkouts;
    private int totalCalories;
    private int totalActiveTime; // in minutes
    private int totalExercises;
}
