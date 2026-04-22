package com.campusai.service.impl;

import com.campusai.entity.Seat;
import com.campusai.mapper.SeatMapper;
import com.campusai.service.SeatService;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import java.util.List;

@Service
public class SeatServiceImpl implements SeatService {

    @Resource
    private SeatMapper seatMapper;

    @Override
    public List<Seat> findByRoomId(Long roomId) {
        return seatMapper.selectByRoomId(roomId);
    }

    @Override
    public void batchInsert(List<Seat> list) {
        seatMapper.batchInsert(list);
    }

    @Override
    public List<Seat> findAll() {
        return seatMapper.selectAll();
    }

    @Override
    public boolean delete(Long id) {
        return seatMapper.delete(id) > 0;
    }
}