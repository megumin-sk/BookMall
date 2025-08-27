package com.woniu.service.utils;


import io.minio.MinioClient;
import io.minio.PutObjectOptions;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Component
@Slf4j
public class MinIoUtil {

    @Resource
    private MinioClient minioClient;
    public Map<String,Object> uploadFile(MultipartFile file, String bucketName) throws Exception {
        HashMap<String, Object> map = new HashMap<>();
        //1.判断文件是否为空
        if (file.isEmpty() || file.getSize() == 0) {
            map.put("code", 500);
            map.put("msg", "上传文件不能为空");
            return map;
        }

        boolean flag = minioClient.bucketExists(bucketName);
        if (!flag) {
            minioClient.makeBucket(bucketName);
        }
        //文件上传
        String originalFilename = file.getOriginalFilename();
        //字符串的subString字符截取
        String suffix = originalFilename.substring(originalFilename.lastIndexOf("."));
        String fileName = bucketName + "_" + System.currentTimeMillis() + "/" + UUID.randomUUID() + suffix;
        InputStream inputStream = file.getInputStream();
        PutObjectOptions putObjectOptions = new PutObjectOptions(inputStream.available(), -1);
        minioClient.putObject(bucketName, fileName, inputStream, putObjectOptions);
        String url = minioClient.getObjectUrl(bucketName, fileName);
        log.info("上传成功");
        map.put("code", 200);
        map.put("msg", "上传成功");
        map.put("url",url);
        return map;
    }
}
