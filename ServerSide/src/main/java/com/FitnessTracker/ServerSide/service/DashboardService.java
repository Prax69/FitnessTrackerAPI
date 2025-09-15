package com.FitnessTracker.ServerSide.service;

import com.FitnessTracker.ServerSide.DTO.WorkoutDTO;
import com.FitnessTracker.ServerSide.entity.Workout;
import com.FitnessTracker.ServerSide.response.DashboardResponse;

import java.util.List;

public interface DashboardService {
    List<WorkoutDTO> getRecentWorkouts(String userId, int limit);

    DashboardResponse getDashboardData(String userId, int limit);

    List<WorkoutDTO> searchWorkouts(String  userId, String searchKey);
}