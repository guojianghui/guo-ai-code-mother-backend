package com.guojiang.guoaicodemother.controller;

import com.guojiang.guoaicodemother.common.BaseResponse;
import com.guojiang.guoaicodemother.common.ResultUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/health")
public class HealthController {

    @GetMapping("/")
    public BaseResponse<String> healthCheck() {
        return ResultUtils.success("Health OK！");
    }

}
