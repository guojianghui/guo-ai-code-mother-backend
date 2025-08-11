package com.guojiang.guoaicodemother.service;


import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Service;


public interface ProjectDownloadService {

    /**
     * 下载项目为 Zip 压缩包（通用）
     *
     * @param projectPath
     * @param downloadFileName
     * @param response
     * @return
     */
    void downloadProjectAsZip(String projectPath, String downloadFileName, HttpServletResponse response);
}
