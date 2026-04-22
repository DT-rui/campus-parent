package com.campusai.mapper;

import com.campusai.entity.StudyRoom;
import org.apache.ibatis.annotations.*;
import java.util.List;

public interface StudyRoomMapper {
    @Select("SELECT * FROM study_room")
    List<StudyRoom> selectAll();

    @Insert("INSERT INTO study_room(name, location) VALUES(#{name}, #{location})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(StudyRoom studyRoom);

    @Update("UPDATE study_room SET name=#{name}, location=#{location} WHERE id=#{id}")
    int update(StudyRoom studyRoom);

    @Delete("DELETE FROM study_room WHERE id=#{id}")
    int delete(Long id);
}