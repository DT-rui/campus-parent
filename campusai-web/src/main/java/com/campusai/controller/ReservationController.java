package com.campusai.controller;

import com.campusai.entity.Reservation;
import com.campusai.common.Result;
import com.campusai.service.ReservationService;
import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/reservation")
public class ReservationController {

    @Resource
    private ReservationService reservationService;

    @GetMapping("/findAll")
    public Result findAll() {
        List<Reservation> list = reservationService.findAll();
        return Result.success(list);
    }

    @PostMapping("/add")
    public Result add(@RequestBody Reservation reservation) {
        reservation.setUserId(1L);
        return reservationService.addReservation(reservation);
    }

    @GetMapping("/findByRoomId")
    public List<Map<String, Object>> findByRoomId(Long roomId) {
        List<Reservation> list = reservationService.findByRoomId(roomId);
        List<Map<String, Object>> result = new ArrayList<>();

        for (Reservation r : list) {
            Map<String, Object> event = new HashMap<>();
            event.put("id", r.getId());
            event.put("title", "座位" + r.getSeatId() + "已预约");
            event.put("start", r.getStartTime().toString());
            event.put("end", r.getEndTime().toString());
            result.add(event);
        }
        return result;
    }
    // 取消预约
    @PostMapping("/cancel")
    public Result cancel(@RequestBody Map<String, Long> params) {
        Long id = params.get("id");
        return reservationService.cancel(id) ? Result.success("取消成功") : Result.error("取消失败");
}

}