package com.FitnessTracker.ServerSide.service;

import com.FitnessTracker.ServerSide.response.DashboardResponse;
import com.FitnessTracker.ServerSide.DTO.WorkoutDTO;
import com.FitnessTracker.ServerSide.util.KPIUtils;
import com.FitnessTracker.ServerSide.util.LogUtils;
import com.FitnessTracker.ServerSide.util.WorkoutUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class DashboardServiceImpl implements DashboardService {

    @Autowired
    private UserService userService;

    Logger logger = LoggerFactory.getLogger(DashboardServiceImpl.class);

    @Override
    public List<WorkoutDTO> getRecentWorkouts(String userId, int limit) {
        logger.info("Fetching recent workouts for user ID: {} with limit: {}", userId, limit);
        List<WorkoutDTO> allWorkouts = userService.getUserWorkouts(userId);
        return WorkoutUtils.sortWorkoutsByDateDesc(allWorkouts).stream()
                .limit(limit)
                .toList();
    }

    public DashboardResponse getDashboardData(String userId, int limit) {
        List<WorkoutDTO> allWorkouts = userService.getUserWorkouts(userId);
        List<WorkoutDTO> pastWorkouts = WorkoutUtils.sortWorkoutsByDateDesc(
                WorkoutUtils.filterPastWorkouts(allWorkouts)
        ).stream().limit(limit).toList();

        int totalCalories = KPIUtils.calculateTotalCalories(pastWorkouts);
        int totalActiveTime = KPIUtils.calculateTotalActiveMinutes(pastWorkouts);
        int totalExercises = KPIUtils.countExercises(pastWorkouts);

        return new DashboardResponse(pastWorkouts, totalCalories, totalActiveTime, totalExercises);
    }

    public List<WorkoutDTO> searchWorkouts(String userId, String searchKey) {
        return userService.searchWorkouts(userId, searchKey);
    }

    @Scheduled(fixedRate = 60000)
    public void calculateKPIs() {
        List<String> userIds = userService.getAllUserIds();
        for (String userId : userIds) {
            DashboardResponse dashboardData = getDashboardData(userId, 5);
            LogUtils.logDashboardKPI(logger, userId, dashboardData);
        }
    }
}
