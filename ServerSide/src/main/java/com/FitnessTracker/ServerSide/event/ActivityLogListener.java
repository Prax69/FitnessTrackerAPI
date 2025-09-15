package com.FitnessTracker.ServerSide.event;

import com.FitnessTracker.ServerSide.entity.ActivityLog;
import com.FitnessTracker.ServerSide.mapper.UniversalMapper;
import com.amazonaws.services.dynamodbv2.datamodeling.DynamoDBMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class ActivityLogListener {

    @Autowired
    private DynamoDBMapper dynamoDBMapper;

    @EventListener
    public void handleActivityLogEvent(ActivityLogEvent event) {

        ActivityLog log = new ActivityLog();
        log.setLogId(UUID.randomUUID().toString());
        log.setUserId(event.getUserId());
        log.setAction(event.getAction());
        log.setDetails(event.getDetails());

        dynamoDBMapper.save(log);
    }
}
