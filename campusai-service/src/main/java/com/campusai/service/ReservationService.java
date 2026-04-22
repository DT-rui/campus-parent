package com.campusai.service;

import com.campusai.entity.Reservation;
import com.campusai.common.Result;
import java.util.List;

public interface ReservationService {
    Result addReservation(Reservation reservation);
    List<Reservation> findByRoomId(Long roomId);
    List<Reservation> findAll();
    // 添加取消预约方法
    boolean cancel(Long id);

}