package com.campusai.mapper;

import com.campusai.entity.Reservation;
import org.apache.ibatis.annotations.*;
import java.time.LocalDateTime;
import java.util.List;

public interface ReservationMapper {
    @Select("SELECT COUNT(*) FROM reservation " +
            "WHERE seat_id = #{seatId} AND status = 1 " +
            "AND start_time < #{endTime} AND end_time > #{startTime}")
    int countConflict(@Param("seatId") Long seatId,
                      @Param("startTime") LocalDateTime startTime,
                      @Param("endTime") LocalDateTime endTime);

    @Insert("INSERT INTO reservation (seat_id, user_id, start_time, end_time, status) " +
            "VALUES (#{seatId}, #{userId}, #{startTime}, #{endTime}, #{status})")
    int insert(Reservation reservation);

    @Select("SELECT r.* FROM reservation r " +
            "JOIN seat s ON r.seat_id = s.id " +
            "WHERE s.room_id = #{roomId} AND r.status = 1")
    List<Reservation> selectByRoomId(@Param("roomId") Long roomId);
// 取消预约（将状态改为 0）
    @Update("UPDATE reservation SET status = 0 WHERE id = #{id}")
    int cancel(Long id);

    @Select("SELECT * FROM reservation WHERE status = 1 ORDER BY start_time DESC")
    List<Reservation> selectAll();
}