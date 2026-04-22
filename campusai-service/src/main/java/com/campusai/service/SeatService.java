package com.campusai.service;

import com.campusai.entity.Seat;
import java.util.List;

public interface SeatService {
    List<Seat> findByRoomId(Long roomId);
    void batchInsert(List<Seat> list);
    List<Seat> findAll();
    boolean delete(Long id);
}