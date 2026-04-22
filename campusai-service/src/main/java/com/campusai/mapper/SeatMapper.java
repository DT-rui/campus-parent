package com.campusai.mapper;

import com.campusai.entity.Seat;
import org.apache.ibatis.annotations.*;
import java.util.List;

public interface SeatMapper {

    // 🔥 修复：手动给别名，room_id AS roomId，seat_no AS seatNo
    @Select("SELECT id, room_id AS roomId, seat_no AS seatNo FROM seat WHERE room_id = #{roomId}")
    List<Seat> selectByRoomId(@Param("roomId") Long roomId);

    @Insert("<script>INSERT INTO seat (room_id, seat_no) VALUES " +
            "<foreach collection='list' item='item' separator=','>" +
            "(#{item.roomId}, #{item.seatNo})" +
            "</foreach></script>")
    int batchInsert(@Param("list") List<Seat> list);

    // 🔥 修复：手动给别名，100% 显示数据
    @Select("SELECT id, room_id AS roomId, seat_no AS seatNo FROM seat")
    List<Seat> selectAll();

    @Delete("DELETE FROM seat WHERE id = #{id}")
    int delete(Long id);
}