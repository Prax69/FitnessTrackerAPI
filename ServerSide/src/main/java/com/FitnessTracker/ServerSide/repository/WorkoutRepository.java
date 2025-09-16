package com.FitnessTracker.ServerSide.repository;

import com.FitnessTracker.ServerSide.entity.ActivityLog;
import com.FitnessTracker.ServerSide.entity.Workout;
import com.amazonaws.services.dynamodbv2.datamodeling.DynamoDBMapper;
import com.amazonaws.services.dynamodbv2.datamodeling.DynamoDBQueryExpression;
import com.amazonaws.services.dynamodbv2.datamodeling.DynamoDBScanExpression;
import com.amazonaws.services.dynamodbv2.model.AttributeValue;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public class WorkoutRepository {

    Logger logger = LoggerFactory.getLogger(WorkoutRepository.class);

    private final DynamoDBMapper dynamoDBMapper;

    public WorkoutRepository(DynamoDBMapper dynamoDBMapper) {
        this.dynamoDBMapper = dynamoDBMapper;
    }

    public void save(Workout workout) {
        dynamoDBMapper.save(workout);
    }


    public List<Workout> findWorkoutByUserId(String userId) {
        logger.info("Finding workouts for userId (query): {}", userId);

        DynamoDBQueryExpression<Workout> queryExpression = new DynamoDBQueryExpression<Workout>()
                .withIndexName("UserIdIndex")
                .withConsistentRead(false)
                .withKeyConditionExpression("userId = :uid")
                .withExpressionAttributeValues(
                        Map.of(":uid", new AttributeValue().withS(userId))
                );
        return dynamoDBMapper.query(Workout.class, queryExpression);
    }

    public List<ActivityLog> findActivityLogsByUserId(String userId) {
        logger.info("Finding activity logs for userId (query): {}", userId);

        DynamoDBQueryExpression<ActivityLog> queryExpression = new DynamoDBQueryExpression<ActivityLog>()
                .withIndexName("UserIdIndex")
                .withConsistentRead(false)
                .withKeyConditionExpression("userId = :uid")
                .withExpressionAttributeValues(
                        Map.of(":uid", new AttributeValue().withS(userId))
                );

        return dynamoDBMapper.query(ActivityLog.class, queryExpression);
    }

    public void delete(Workout workout) {
        dynamoDBMapper.delete(workout);
    }
}