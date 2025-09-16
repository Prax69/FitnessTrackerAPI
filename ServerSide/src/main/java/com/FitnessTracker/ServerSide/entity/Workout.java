package com.FitnessTracker.ServerSide.entity;

import com.amazonaws.services.dynamodbv2.datamodeling.DynamoDBHashKey;
import com.amazonaws.services.dynamodbv2.datamodeling.DynamoDBIndexHashKey;
import com.amazonaws.services.dynamodbv2.datamodeling.DynamoDBTable;
import lombok.Data;
import lombok.NoArgsConstructor;

@DynamoDBTable(tableName = "Workouts")
@Data
@NoArgsConstructor
public class Workout {
    @DynamoDBHashKey(attributeName = "workoutId")
    private String workoutId;

    private String name;
    private int duration; // in minutes
    private int caloriesBurned;
    private String description;
    private int numberOfExercises;

    private String dateAndTime;

    private String userId;

    @DynamoDBIndexHashKey(globalSecondaryIndexName = "UserIdIndex", attributeName = "userId")
    public String getUserId() {
        return userId;
    }
}