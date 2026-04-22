package com.campusai.controller;
import com.campusai.common.Result;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import java.io.File;
import java.util.UUID;

@RestController
@RequestMapping("/upload")
public class UploadController {
    @PostMapping("/image")
    public Result upload(MultipartFile file) throws Exception {
        try {
            if (file == null || file.isEmpty()) {
                return Result.error("上传文件不能为空");
            }

            String originalFilename = file.getOriginalFilename();
            if (originalFilename == null || originalFilename.isEmpty()) {
                return Result.error("文件名无效");
            }

            String path = System.getProperty("user.dir") + "/campusai-web/src/main/webapp/images/";
            File uploadDir = new File(path);
            if (!uploadDir.exists()) {
                uploadDir.mkdirs();
            }

            String destFileName = originalFilename;
            File destFile = new File(path + destFileName);
            
            if (destFile.exists()) {
                destFile.delete();
            }
            
            file.transferTo(destFile);

            return Result.success("/images/" + destFileName);
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("图片上传失败：" + e.getMessage());
        }
    }
}