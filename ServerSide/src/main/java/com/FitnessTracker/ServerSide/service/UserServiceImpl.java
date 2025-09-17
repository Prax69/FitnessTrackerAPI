package com.FitnessTracker.ServerSide.service;

import com.FitnessTracker.ServerSide.DTO.ActivityLogDTO;
import com.FitnessTracker.ServerSide.DTO.UserDTO;
import com.FitnessTracker.ServerSide.DTO.WorkoutDTO;
import com.FitnessTracker.ServerSide.entity.ActivityLog;
import com.FitnessTracker.ServerSide.entity.Workout;
import com.FitnessTracker.ServerSide.event.ActivityLogEvent;
import com.FitnessTracker.ServerSide.mapper.UniversalMapper;
import com.FitnessTracker.ServerSide.repository.UserRepository;
import com.FitnessTracker.ServerSide.entity.User;
import com.FitnessTracker.ServerSide.repository.WorkoutRepository;
import com.FitnessTracker.ServerSide.util.ObjectUtils;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class UserServiceImpl implements UserService {

    Logger logger = LoggerFactory.getLogger(UserServiceImpl.class);

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private WorkoutRepository workoutRepository;

    @Autowired
    private ApplicationEventPublisher eventPublisher;

    @Autowired
    UniversalMapper mapper;

    @Override
    public UserDTO getUserById(Long userId) {
        logger.info("Fetching user with ID: " + userId);
        return mapper.map(userRepository.findById(userId.toString()), UserDTO.class);
    }

    @Override
    public UserDTO createUser(User user) {

        Boolean isNewUser = ObjectUtils.isNull(user.getUserId());
        System.out.println(isNewUser);
        if(!isNewUser){
            throw new RuntimeException("User ID should not be provided for new users!");
        }

        if (ObjectUtils.isNull(user.getUserId())) {
            logger.info("Creating new user with generated ID");
            user.setUserId(UUID.randomUUID().toString());
        }

        List<User> existingUsers = userRepository.findAll();
        existingUsers.removeIf(u -> !u.getEmail().equals(user.getEmail()));

        if (ObjectUtils.isNotNull(existingUsers) && !existingUsers.isEmpty()) {
            throw new RuntimeException("Email already exists!");
        }

        userRepository.save(user);

        if (ObjectUtils.isNotNull(user.getWorkouts())) {
            logger.info("Saving associated workouts for user ID: " + user.getUserId());
            for (Workout workout : user.getWorkouts()) {
                workout.setWorkoutId(UUID.randomUUID().toString());
                workout.setUserId(user.getUserId());
                workoutRepository.save(workout);
            }
        }
        return mapper.map(user, UserDTO.class);
    }

    @Override
    public List<UserDTO> getAllUsers() {
        logger.info("Fetching all users");
        return userRepository.findAll().stream()
                .map(user -> mapper.map(user, UserDTO.class))
                .toList();
    }

    @Override
    public List<String> getAllUserIds() {
        logger.info("Fetching all user IDs");
        return userRepository.findAllUserIds();
    }

    @Override
    public List<WorkoutDTO> getUserWorkouts(String userId) {
        logger.info("Fetching workouts for user ID: " + userId);
        return workoutRepository.findWorkoutByUserId(userId).stream()
                .map(workout -> mapper.map(workout, WorkoutDTO.class))
                .toList();
    }

    @Override
    public WorkoutDTO addWorkoutToUser(String userId, Workout workout) {
        logger.info("Adding workout to user ID: " + userId);
        User user = userRepository.findById(userId);

        workout.setWorkoutId(UUID.randomUUID().toString());
        workout.setUserId(userId);
        workoutRepository.save(workout);

        if (ObjectUtils.isNull(user.getWorkouts())) {
            user.setWorkouts(new ArrayList<>());
        }
        logger.info("Workout added with ID: " + workout.getWorkoutId());
        user.getWorkouts().add(workout);
        userRepository.save(user);

        eventPublisher.publishEvent(
                new ActivityLogEvent(this, userId, "WORKOUT_CREATED",
                        "Workout added: " + workout.getName() + " (" + workout.getDuration() + " mins)")
        );
        return mapper.map(workout, WorkoutDTO.class);
    }

    @Override
    public void deleteWorkout(String userId, String workoutId) {
        logger.info("Inside deleteWorkout in service");
        User user = userRepository.findById(userId);
        if (ObjectUtils.isNotNull(user) && ObjectUtils.isNotNull(user.getWorkouts())) {
            Workout workoutToDelete = null;
            for (Workout workout : user.getWorkouts()) {
                if (workout.getWorkoutId().equals(workoutId)) {
                    logger.info("Deleting workout with ID: " + workoutId + " for user ID: " + userId);
                    workoutToDelete = workout;
                    break;
                }
            }
            if (ObjectUtils.isNotNull(workoutToDelete)) {
                user.getWorkouts().remove(workoutToDelete);
                userRepository.save(user);
                eventPublisher.publishEvent(
                        new ActivityLogEvent(this, userId, "WORKOUT_DELETED",
                                "Workout deleted: " +
                                        workoutToDelete.getName() +
                                        " (" + workoutToDelete.getDuration() +
                                        " mins)")
                );
                workoutRepository.delete(workoutToDelete);
            } else {
                logger.info("Workout with ID: " + workoutId + " not found for user ID: " + userId);
            }
        }
    }

    @Override
    public void deleteUser(String userId) {
        logger.info("Deleting user with ID: " + userId);
        User user = userRepository.findById(userId);
        if (ObjectUtils.isNotNull(user)) {
            List<Workout> workouts = workoutRepository.findWorkoutByUserId(userId);
            if (ObjectUtils.isNotNull(workouts)) {
                for (Workout workout : workouts) {
                    workoutRepository.delete(workout);
                }
            }
            userRepository.delete(user);
        }
    }

    @Override
    public List<ActivityLogDTO> getActivityLogs(String userId) {
        DateTimeFormatter formatter = DateTimeFormatter.ISO_DATE_TIME;
        logger.info("Fetching activity logs for user ID: " + userId);
        List<ActivityLog> activityLogs = new ArrayList<>(workoutRepository.findActivityLogsByUserId(userId));
        activityLogs.sort((a, b) -> {
            LocalDateTime dateA = LocalDateTime.parse(a.getDateTime(), formatter);
            LocalDateTime dateB = LocalDateTime.parse(b.getDateTime(), formatter);
            return dateB.compareTo(dateA);
        });

        return activityLogs.stream()
                .map(log -> mapper.map(log, ActivityLogDTO.class))
                .toList();
    }

    @Override
    public List<WorkoutDTO> searchWorkouts(String userId, String searchKey) {
        return getUserWorkouts(userId).stream()
                .filter(workout -> workout.getName().toLowerCase().contains(searchKey.toLowerCase()))
                .toList();
    }

    @Override
    public UserDTO findByEmail(String email) {
        logger.info("Finding user by email: " + email);
        return mapper.map(userRepository.findByEmail(email), UserDTO.class);
    }
}
