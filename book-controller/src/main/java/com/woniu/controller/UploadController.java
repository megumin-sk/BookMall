package com.woniu.controller;

import com.woniu.service.utils.MinIoUtil;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.util.Map;

/**
 * @Classname UploadController
 * @Description TODO
 * @Date 2025/8/18 11:22
 * @Created by pc
 */
@RestController
@RequestMapping("/upload")
public class UploadController {
    @Resource
    private MinIoUtil minioUtil;

    @PostMapping
    public Map<String,Object> upload(MultipartFile file) throws Exception {
        return minioUtil.uploadFile(file, "data");
    }
}
