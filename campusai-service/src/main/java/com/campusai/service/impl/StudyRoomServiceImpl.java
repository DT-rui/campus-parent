package com.campusai.service.impl;

import com.campusai.entity.StudyRoom;
import com.campusai.mapper.StudyRoomMapper;
import com.campusai.service.StudyRoomService;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import java.util.List;

@Service
public class StudyRoomServiceImpl implements StudyRoomService {

    @Resource
    private StudyRoomMapper studyRoomMapper;

    @Override
    public List<StudyRoom> findAll() {
        return studyRoomMapper.selectAll();
    }

    @Override
    public boolean add(StudyRoom studyRoom) {
        return studyRoomMapper.insert(studyRoom) > 0;
    }

    @Override
    public boolean update(StudyRoom studyRoom) {
        return studyRoomMapper.update(studyRoom) > 0;
    }

    @Override
    public boolean delete(Long id) {
        return studyRoomMapper.delete(id) > 0;
    }
}