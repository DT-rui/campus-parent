package com.campusai.service;

import com.campusai.entity.StudyRoom;
import java.util.List;

public interface StudyRoomService {
    List<StudyRoom> findAll();
    
    boolean add(StudyRoom studyRoom);
    
    boolean update(StudyRoom studyRoom);
    
    boolean delete(Long id);
}