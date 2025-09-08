package com.FitnessTracker.ServerSide.repository;

import com.FitnessTracker.ServerSide.entity.ActivityLog;
import com.FitnessTracker.ServerSide.entity.Workout;
import com.amazonaws.services.dynamodbv2.datamodeling.DynamoDBMapper;
import com.amazonaws.services.dynamodbv2.datamodeling.DynamoDBScanExpression;
import com.amazonaws.services.dynamodbv2.model.AttributeValue;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public class WorkoutRepository {

    private final DynamoDBMapper dynamoDBMapper;

    public WorkoutRepository(DynamoDBMapper dynamoDBMapper) {
        this.dynamoDBMapper = dynamoDBMapper;
    }

    public void save(Workout workout) {
        dynamoDBMapper.save(workout);
    }

    public List<Workout> findWorkoutByUserId(String userId) {
        DynamoDBScanExpression scanExpression = new DynamoDBScanExpression()
                .withFilterExpression("userId = :uid")
                .withExpressionAttributeValues(
                        Map.of(":uid", new AttributeValue().withS(userId))
                );
        return dynamoDBMapper.scan(Workout.class, scanExpression);
    }

    public List<ActivityLog> findActivityLogsByUserId(String userId) {
        DynamoDBScanExpression scanExpression = new DynamoDBScanExpression()
                .withFilterExpression("userId = :uid")
                .withExpressionAttributeValues(
                        Map.of(":uid", new AttributeValue().withS(userId))
                );
        return dynamoDBMapper.scan(ActivityLog.class, scanExpression);
    }

    public void delete(Workout workout) {
        dynamoDBMapper.delete(workout);
    }
}