package com.FitnessTracker.ServerSide.util;

import com.FitnessTracker.ServerSide.DTO.WorkoutDTO;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
public class KPIUtils {

    public static int calculateTotalCalories(List<WorkoutDTO> workouts) {
        return workouts.stream()
                .filter(w -> DateTimeUtils.isToday(DateTimeUtils.parseSafe(w.getDateAndTime())))
                .mapToInt(WorkoutDTO::getCaloriesBurned)
                .sum();
    }

    public static int calculateTotalActiveMinutes(List<WorkoutDTO> workouts) {
        return workouts.stream()
                .filter(w -> DateTimeUtils.isToday(DateTimeUtils.parseSafe(w.getDateAndTime())))
                .mapToInt(WorkoutDTO::getDuration)
                .sum();
    }

    public static int countExercises(List<WorkoutDTO> workouts) {
        return workouts.size();
    }
}
