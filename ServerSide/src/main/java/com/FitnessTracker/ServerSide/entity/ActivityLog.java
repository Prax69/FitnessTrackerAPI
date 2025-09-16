package com.FitnessTracker.ServerSide.entity;


import com.amazonaws.services.dynamodbv2.datamodeling.DynamoDBIndexHashKey;
import lombok.Data;
import com.amazonaws.services.dynamodbv2.datamodeling.DynamoDBAttribute;
import com.amazonaws.services.dynamodbv2.datamodeling.DynamoDBHashKey;
import com.amazonaws.services.dynamodbv2.datamodeling.DynamoDBTable;

import java.time.LocalDateTime;
import java.util.UUID;

@DynamoDBTable(tableName = "ActivityLogs")
@Data
public class ActivityLog {

    @DynamoDBHashKey(attributeName = "logId")
    private String logId = UUID.randomUUID().toString();

    @DynamoDBAttribute(attributeName = "userId")
    private String userId;

    @DynamoDBAttribute(attributeName = "action")
    private String action;

    @DynamoDBAttribute(attributeName = "details")
    private String details;

    @DynamoDBAttribute(attributeName = "dateTime")
    private String dateTime = LocalDateTime.now().toString();

    @DynamoDBIndexHashKey(globalSecondaryIndexName = "UserIdIndex", attributeName = "userId")
    public String getUserId() {
        return userId;
    }
}