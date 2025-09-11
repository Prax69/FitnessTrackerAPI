package com.FitnessTracker.ServerSide.service;

import com.FitnessTracker.ServerSide.entity.Workout;
import com.FitnessTracker.ServerSide.response.DashboardResponse;
import com.FitnessTracker.ServerSide.DTO.WorkoutDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;


@Service
public class DashboardServiceImpl implements DashboardService {

    @Autowired
    private UserService userService;

    Logger logger = LoggerFactory.getLogger(DashboardServiceImpl.class);

    @Override
    public List<WorkoutDTO> getRecentWorkouts(String userId, int limit) {

        logger.info("Fetching recent workouts for user ID: " + userId + " with limit: " + limit);

        List<WorkoutDTO> allWorkouts = userService.getUserWorkouts(userId);
        if (allWorkouts != null && !allWorkouts.isEmpty()) {
            System.out.println("Inside if of getRecentWorkouts");
            return allWorkouts.stream()
                    .sorted((w1, w2) -> w2.getDateAndTime().compareTo(w1.getDateAndTime()))
                    .limit(limit)
                    .toList();
        }

        return new ArrayList<>();
    }

    private boolean isWorkoutToday(String dateAndTime, LocalDateTime now, DateTimeFormatter formatter) {
        try {
            LocalDateTime workoutTime = LocalDateTime.parse(dateAndTime, formatter);
            return workoutTime.toLocalDate().isEqual(now.toLocalDate());
        } catch (Exception e) {
            // log & skip malformed date strings
            logger.warn("Invalid workout date format: " + dateAndTime, e);
            return false;
        }
    }

    public DashboardResponse getDashboardData(String userId, int limit) {
        List<WorkoutDTO> recentWorkouts = getRecentWorkouts(userId, limit);

        List<WorkoutDTO> allWorkouts = userService.getUserWorkouts(userId);
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ISO_DATE_TIME;
        List<WorkoutDTO> pastWorkouts = allWorkouts.stream()
                .filter(workout -> {
                    try {
                        LocalDateTime workoutTime = LocalDateTime.parse(workout.getDateAndTime(), formatter);
                        return workoutTime.isBefore(now);
                    } catch (Exception e) {
                        // log & skip malformed date strings
                        logger.warn("Invalid workout date format: " + workout.getDateAndTime(), e);
                        return false;
                    }
                })
                .sorted((w1, w2) -> {
                    LocalDateTime t1 = LocalDateTime.parse(w1.getDateAndTime(), formatter);
                    LocalDateTime t2 = LocalDateTime.parse(w2.getDateAndTime(), formatter);
                    return t2.compareTo(t1);
                })
                .limit(limit)
                .toList();

        int totalCalories = pastWorkouts.stream()
                .filter(workout -> isWorkoutToday(workout.getDateAndTime(), now, formatter))
                .mapToInt(WorkoutDTO::getCaloriesBurned)
                .sum();

        int totalActiveTime = pastWorkouts.stream()
                .filter(workout -> isWorkoutToday(workout.getDateAndTime(), now, formatter))
                .mapToInt(WorkoutDTO::getDuration)
                .sum();

        int totalExercises = pastWorkouts.size();
//        System.out.println(now);

        return new DashboardResponse(recentWorkouts, totalCalories, totalActiveTime, totalExercises);
    }

    @Scheduled(fixedRate = 60000)
    public void calculateKPIs() {
        List<String> userIds = userService.getAllUserIds();

        for (String userId : userIds) {
            DashboardResponse dashboardData = getDashboardData(userId, 5);
            logger.info("KPIs for user ID: " + userId +
                    " | Total Calories: " + dashboardData.getTotalCalories() +
                    " | Total Active Time: " + dashboardData.getTotalActiveTime() +
                    " | Total Exercises: " + dashboardData.getTotalExercises());
        }
    }
}