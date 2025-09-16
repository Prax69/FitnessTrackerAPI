package com.FitnessTracker.ServerSide.entity;


import com.amazonaws.services.dynamodbv2.datamodeling.DynamoDBAttribute;
import com.amazonaws.services.dynamodbv2.datamodeling.DynamoDBHashKey;
import com.amazonaws.services.dynamodbv2.datamodeling.DynamoDBIndexHashKey;
import com.amazonaws.services.dynamodbv2.datamodeling.DynamoDBTable;
import lombok.Data;
import lombok.NoArgsConstructor;


import java.util.List;


@DynamoDBTable(tableName = "Users")
@Data
@NoArgsConstructor
public class User {
    @DynamoDBHashKey(attributeName = "userId")
    private String userId;
    @DynamoDBAttribute(attributeName = "username")
    private String username;
    @DynamoDBAttribute(attributeName = "email")
    private String email;
    @DynamoDBAttribute(attributeName = "password")
    private String password;
    private List<Workout> workouts;
    private List<ActivityLog> activityLogs;


    @DynamoDBIndexHashKey(globalSecondaryIndexName = "EmailIndex", attributeName = "email")
    public String getEmail() {
        return email;
    }
}
