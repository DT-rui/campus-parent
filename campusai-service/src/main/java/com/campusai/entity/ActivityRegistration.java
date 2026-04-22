package com.campusai.entity;
import java.io.Serializable;
import java.time.LocalDateTime;
import lombok.Data;

@Data
public class ActivityRegistration implements Serializable {
    private Long id;
    private Long activityId;
    private Long userId;
    private LocalDateTime registerTime;
}
