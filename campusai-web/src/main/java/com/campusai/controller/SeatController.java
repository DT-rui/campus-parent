package com.campusai.controller;

import com.campusai.entity.Seat;
import com.campusai.common.Result;
import com.campusai.service.SeatService;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/seat")
public class SeatController {

    @Resource
    private SeatService seatService;

    @GetMapping("/findAll")
    public Result findAll() {
        List<Seat> list = seatService.findAll();
        return Result.success(list);
    }

    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Long id) {
        return seatService.delete(id) ? Result.success("删除成功") : Result.error("删除失败");
    }

    @GetMapping("/findByRoomId")
    public Result findByRoomId(Long roomId) {
        List<Seat> list = seatService.findByRoomId(roomId);
        return Result.success(list);
    }

    @GetMapping("/downloadTemplate")
    public void downloadTemplate(HttpServletResponse response) throws Exception {
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setHeader("Content-Disposition", "attachment;filename=seat_template.xlsx");

        XSSFWorkbook workbook = new XSSFWorkbook();
        XSSFSheet sheet = workbook.createSheet("座位模板");
        XSSFRow row = sheet.createRow(0);
        row.createCell(0).setCellValue("自习室ID(room_id)");
        row.createCell(1).setCellValue("座位号(seat_no)");

        workbook.write(response.getOutputStream());
        workbook.close();
    }

    @PostMapping("/batchImport")
    public Result batchImport(@RequestParam("file") MultipartFile file) throws Exception {
        XSSFWorkbook workbook = new XSSFWorkbook(file.getInputStream());
        XSSFSheet sheet = workbook.getSheetAt(0);
        List<Seat> seatList = new ArrayList<>();

        for (int i = 1; i <= sheet.getLastRowNum(); i++) {
            XSSFRow row = sheet.getRow(i);
            if (row == null) continue;

            Long roomId = (long) row.getCell(0).getNumericCellValue();
            String seatNo = row.getCell(1).getStringCellValue();

            Seat seat = new Seat();
            seat.setRoomId(roomId);
            seat.setSeatNo(seatNo);
            seatList.add(seat);
        }

        seatService.batchInsert(seatList);
        workbook.close();
        return Result.success("批量导入成功，共导入" + seatList.size() + "个座位");
    }
}