package com.FitnessTracker.ServerSide.service;

import com.FitnessTracker.ServerSide.DTO.ActivityLogDTO;
import com.FitnessTracker.ServerSide.DTO.UserDTO;
import com.FitnessTracker.ServerSide.DTO.WorkoutDTO;
import com.FitnessTracker.ServerSide.entity.ActivityLog;
import com.FitnessTracker.ServerSide.entity.User;
import com.FitnessTracker.ServerSide.entity.Workout;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface UserService {
    UserDTO getUserById(Long userId);

    UserDTO createUser(User user);

    List<UserDTO> getAllUsers();

    List<WorkoutDTO> getUserWorkouts(String userId);

    WorkoutDTO addWorkoutToUser(String userId, Workout workout);

    void deleteUser(String userId);

    void deleteWorkout(String userId, String workoutId);

    UserDTO findByEmail(String email);

    List<String> getAllUserIds();

    List<ActivityLogDTO> getActivityLogs(String userId);

    List<WorkoutDTO> searchWorkouts(String userId, String searchKey);
}