package com.campusai.entity;

import lombok.Data;

@Data
public class ActivityRegistrationReport {
    private Long activityId;
    private String activityName;
    private Integer registrationCount;
    private String activityType;
    private String activityStatus;
}
