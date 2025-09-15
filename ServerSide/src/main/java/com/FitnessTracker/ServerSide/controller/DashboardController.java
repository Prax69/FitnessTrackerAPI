package com.FitnessTracker.ServerSide.controller;

import com.FitnessTracker.ServerSide.DTO.WorkoutDTO;
import com.FitnessTracker.ServerSide.response.DashboardResponse;
import com.FitnessTracker.ServerSide.service.DashboardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    @Autowired
    DashboardService dashboardService;

    @GetMapping("/workouts/{userId}")
    public DashboardResponse getRecentWorkouts(@PathVariable String userId) {
        return dashboardService.getDashboardData(userId, 3);
    }

    @GetMapping("/workouts/{userId}/{searchKey}")
    public List<WorkoutDTO> searchWorkouts(@PathVariable String userId, @PathVariable String searchKey) {
        return dashboardService.searchWorkouts(userId, searchKey);
    }
}