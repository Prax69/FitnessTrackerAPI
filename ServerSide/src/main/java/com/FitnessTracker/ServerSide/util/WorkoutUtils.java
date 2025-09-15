package com.FitnessTracker.ServerSide.util;

import com.FitnessTracker.ServerSide.DTO.WorkoutDTO;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class WorkoutUtils {

    public static List<WorkoutDTO> filterPastWorkouts(List<WorkoutDTO> workouts) {
        return workouts.stream()
                .filter(w -> DateTimeUtils.isBeforeNow(DateTimeUtils.parseSafe(w.getDateAndTime())))
                .collect(Collectors.toList());
    }

    public static List<WorkoutDTO> sortWorkoutsByDateDesc(List<WorkoutDTO> workouts) {
        return workouts.stream()
                .sorted((w1, w2) -> DateTimeUtils.compareDescending(
                        DateTimeUtils.parseSafe(w1.getDateAndTime()),
                        DateTimeUtils.parseSafe(w2.getDateAndTime())
                ))
                .collect(Collectors.toList());
    }
}
