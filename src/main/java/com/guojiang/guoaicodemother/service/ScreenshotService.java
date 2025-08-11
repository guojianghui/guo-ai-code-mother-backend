package com.guojiang.guoaicodemother.service;

/**
 * 截图服务
 */
public interface ScreenshotService {

    /**
     * 通用截图服务
     *
     * @param webUrl
     * @return 可访问的图片地址
     */
    String generateAndUploadScreenshot(String webUrl);
}
