package com.campusai.service.impl;

import com.campusai.entity.Reservation;
import com.campusai.mapper.ReservationMapper;
import com.campusai.service.ReservationService;
import com.campusai.common.Result;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import javax.annotation.Resource;
import java.time.Duration;
import java.util.List;

@Service
public class ReservationServiceImpl implements ReservationService {

    @Resource
    private ReservationMapper reservationMapper;

    private boolean checkConflict(Long seatId, Reservation reservation) {
        int count = reservationMapper.countConflict(
                seatId,
                reservation.getStartTime(),
                reservation.getEndTime()
        );
        return count == 0;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Result addReservation(Reservation reservation) {
        if (!checkConflict(reservation.getSeatId(), reservation)) {
            return Result.error("该时段座位已被预约，无法重复预约！");
        }

        long hours = Duration.between(reservation.getStartTime(), reservation.getEndTime()).toHours();
        if (hours > 2) {
            return Result.error("单次最多预约2小时！");
        }

        reservation.setStatus(1);
        int rows = reservationMapper.insert(reservation);
        return rows > 0 ? Result.success("预约成功") : Result.error("预约失败");
    }

    @Override
    public List<Reservation> findByRoomId(Long roomId) {
        return reservationMapper.selectByRoomId(roomId);
    }

    @Override
    public List<Reservation> findAll() {
        return reservationMapper.selectAll();
    }
    @Override
    public boolean cancel(Long id) {
        return reservationMapper.cancel(id) > 0;
}

}