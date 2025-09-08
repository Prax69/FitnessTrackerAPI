package com.FitnessTracker.ServerSide.event;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.springframework.context.ApplicationEvent;


@Getter
@Setter
public class ActivityLogEvent extends ApplicationEvent {
    private final String userId;
    private final String action;
    private final String details;

    public ActivityLogEvent(Object source, String userId, String action, String details) {
        super(source);
        this.userId = userId;
        this.action = action;
        this.details = details;
    }

}
