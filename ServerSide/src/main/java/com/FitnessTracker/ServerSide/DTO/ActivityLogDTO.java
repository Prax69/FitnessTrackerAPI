package com.FitnessTracker.ServerSide.DTO;

import lombok.Data;

@Data
public class ActivityLogDTO {

    private String logId;
    private String userId;
    private String action;
    private String details;
    private String dateTime;

}
