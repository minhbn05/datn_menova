package com.example.datn_menova_project.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.Map;

@Controller
public class TestController {

    @GetMapping("/test")
    public String testPage() {
        return "test";
    }

}
