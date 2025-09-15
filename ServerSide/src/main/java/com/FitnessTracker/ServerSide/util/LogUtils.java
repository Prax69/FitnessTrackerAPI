package com.FitnessTracker.ServerSide.util;

import com.FitnessTracker.ServerSide.response.DashboardResponse;
import org.slf4j.Logger;
import org.springframework.stereotype.Component;

@Component
public class LogUtils {
    public static void logDashboardKPI(Logger logger, String userId, DashboardResponse dashboardData) {
        logger.info("KPIs for user ID: {} | Total Calories: {} | Total Active Time: {} | Total Exercises: {}",
                userId, dashboardData.getTotalCalories(), dashboardData.getTotalActiveTime(), dashboardData.getTotalExercises());
    }
}
