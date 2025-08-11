package com.guojiang.guoaicodemother.utils;

import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@Slf4j
@SpringBootTest
class WebScreenshotUtilsTest {

    @Test
    void saveWebScreenshot() {
        String url = "https://www.baidu.com";
        String screenshotPath = WebScreenshotUtils.saveWebScreenshot(url);
        Assertions.assertNotNull(screenshotPath);
    }
}