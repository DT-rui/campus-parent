package com.campusai.entity;

import lombok.Data;

@Data
public class Seat {
    private Long id;
    private Long roomId;
    private String seatNo;
}