package com.campusai.controller;

import com.campusai.entity.StudyRoom;
import com.campusai.common.Result;
import com.campusai.service.StudyRoomService;
import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import java.util.List;

@RestController
@RequestMapping("/studyRoom")
public class StudyRoomController {

    @Resource
    private StudyRoomService studyRoomService;

    @GetMapping("/findAll")
    public Result findAll() {
        List<StudyRoom> list = studyRoomService.findAll();
        return Result.success(list);
    }

    @PostMapping("/add")
    public Result add(@RequestBody StudyRoom studyRoom) {
        return studyRoomService.add(studyRoom) ? Result.success("新增成功") : Result.error("新增失败");
    }

    @PutMapping("/update")
    public Result update(@RequestBody StudyRoom studyRoom) {
        return studyRoomService.update(studyRoom) ? Result.success("修改成功") : Result.error("修改失败");
    }

    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Long id) {
        return studyRoomService.delete(id) ? Result.success("删除成功") : Result.error("删除失败");
    }
}